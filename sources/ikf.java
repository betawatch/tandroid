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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ikf implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public dkb c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ etf f;

    public ikf(etf etfVar) {
        this.f = etfVar;
        qf9 qf9Var = new qf9(Looper.getMainLooper(), new cif(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(qf9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(aof aofVar) {
        Throwable th;
        ikf ikfVar;
        p35 N;
        etf etfVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(aofVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(aofVar);
                        ((ScheduledExecutorService) this.f.c).execute(new rze(this, (byte) 1));
                        return true;
                    }
                    this.d.add(aofVar);
                    n4f.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        N = p35.N();
                        etfVar = this.f;
                        try {
                            context = (Context) etfVar.b;
                            ikfVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            ikfVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        ikfVar = this;
                    }
                    try {
                        try {
                            if (N.S(context, context.getClass().getName(), intent, ikfVar, 1)) {
                                ((ScheduledExecutorService) etfVar.c).schedule(new rze(ikfVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                ikfVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            ikfVar.c("Unable to bind to service", e);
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
                    ikfVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                ikfVar = this;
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
        p35.N().Q((Context) this.f.b, this);
        t40 t40Var = new t40(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((aof) it.next()).c(t40Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((aof) sparseArray.valueAt(i)).c(t40Var);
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
            p35.N().Q((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new yv4(this, iBinder, (byte) 21));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new rze(this, (byte) 2));
    }
}
