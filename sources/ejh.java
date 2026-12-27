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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ejh implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public l8b c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ bsh f;

    public ejh(bsh bshVar) {
        this.f = bshVar;
        lq9 lq9Var = new lq9(Looper.getMainLooper(), new zgh(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(lq9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(wmh wmhVar) {
        Throwable th;
        ejh ejhVar;
        kb5 Q0;
        bsh bshVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(wmhVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(wmhVar);
                        ((ScheduledExecutorService) this.f.c).execute(new nyg(this, (byte) 1));
                        return true;
                    }
                    this.d.add(wmhVar);
                    g4h.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        Q0 = kb5.Q0();
                        bshVar = this.f;
                        try {
                            context = (Context) bshVar.b;
                            ejhVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            ejhVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        ejhVar = this;
                    }
                    try {
                        try {
                            if (Q0.X0(context, context.getClass().getName(), intent, ejhVar, 1)) {
                                ((ScheduledExecutorService) bshVar.c).schedule(new nyg(ejhVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                ejhVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            ejhVar.c("Unable to bind to service", e);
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
                    ejhVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                ejhVar = this;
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
        kb5.Q0().W0((Context) this.f.b, this);
        n60 n60Var = new n60(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((wmh) it.next()).c(n60Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((wmh) sparseArray.valueAt(i)).c(n60Var);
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
            kb5.Q0().W0((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new sxf(this, iBinder, (byte) 19));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new nyg(this, (byte) 2));
    }
}
