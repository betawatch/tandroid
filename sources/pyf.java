// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pyf implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public t7b c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ l7g f;

    public pyf(l7g l7gVar) {
        this.f = l7gVar;
        rp9 rp9Var = new rp9(Looper.getMainLooper(), new kwf(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(rp9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(h2g h2gVar) {
        Throwable th;
        pyf pyfVar;
        ob5 y;
        l7g l7gVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(h2gVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(h2gVar);
                        ((ScheduledExecutorService) this.f.c).execute(new ydf(this, (byte) 1));
                        return true;
                    }
                    this.d.add(h2gVar);
                    rjf.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        y = ob5.y();
                        l7gVar = this.f;
                        try {
                            context = (Context) l7gVar.b;
                            pyfVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            pyfVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        pyfVar = this;
                    }
                    try {
                        try {
                            if (y.G(context, context.getClass().getName(), intent, pyfVar, 1)) {
                                ((ScheduledExecutorService) l7gVar.c).schedule(new ydf(pyfVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                pyfVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            pyfVar.c("Unable to bind to service", e);
                            return true;
                        }
                        return true;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    pyfVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                pyfVar = this;
                th = th;
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final synchronized void b(String str) {
        c(str, null);
    }

    public final synchronized void c(String str, SecurityException securityException) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
        }
        byte b = this.a;
        if (b == 0) {
            throw new IllegalStateException();
        }
        if (b != 1 && b != 2) {
            if (b != 3) {
                return;
            }
            this.a = (byte) 4;
            return;
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Unbinding service");
        }
        this.a = (byte) 4;
        ob5.y().F((Context) this.f.b, this);
        p60 p60Var = new p60(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((h2g) it.next()).c(p60Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((h2g) sparseArray.valueAt(i)).c(p60Var);
                i++;
            }
        }
    }

    public final synchronized void d() {
        if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.a = (byte) 3;
            ob5.y().F((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new dde(this, iBinder, (byte) 19));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new ydf(this, (byte) 2));
    }
}
