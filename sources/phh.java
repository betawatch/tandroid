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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class phh implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public m7b c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ mqh f;

    public phh(mqh mqhVar) {
        this.f = mqhVar;
        mp9 mp9Var = new mp9(Looper.getMainLooper(), new kfh(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(mp9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(hlh hlhVar) {
        Throwable th;
        phh phhVar;
        jb5 Q0;
        mqh mqhVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(hlhVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(hlhVar);
                        ((ScheduledExecutorService) this.f.c).execute(new ywg(this, (byte) 1));
                        return true;
                    }
                    this.d.add(hlhVar);
                    t2h.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        Q0 = jb5.Q0();
                        mqhVar = this.f;
                        try {
                            context = (Context) mqhVar.b;
                            phhVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            phhVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        phhVar = this;
                    }
                    try {
                        try {
                            if (Q0.X0(context, context.getClass().getName(), intent, phhVar, 1)) {
                                ((ScheduledExecutorService) mqhVar.c).schedule(new ywg(phhVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                phhVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            phhVar.c("Unable to bind to service", e);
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
                    phhVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                phhVar = this;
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
        jb5.Q0().W0((Context) this.f.b, this);
        n60 n60Var = new n60(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((hlh) it.next()).c(n60Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((hlh) sparseArray.valueAt(i)).c(n60Var);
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
            jb5.Q0().W0((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new dwf(this, iBinder, (byte) 19));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new ywg(this, (byte) 2));
    }
}
