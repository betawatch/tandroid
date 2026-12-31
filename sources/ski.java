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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ski implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public mqg c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ nti f;

    public ski(nti ntiVar) {
        this.f = ntiVar;
        od9 od9Var = new od9(Looper.getMainLooper(), new nii(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(od9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(joi joiVar) {
        Throwable th;
        ski skiVar;
        jt2 m;
        nti ntiVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(joiVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(joiVar);
                        ((ScheduledExecutorService) this.f.c).execute(new c0i(this, (byte) 1));
                        return true;
                    }
                    this.d.add(joiVar);
                    z6i.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        m = jt2.m();
                        ntiVar = this.f;
                        try {
                            context = (Context) ntiVar.b;
                            skiVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            skiVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        skiVar = this;
                    }
                    try {
                        try {
                            if (m.w(context, context.getClass().getName(), intent, skiVar, 1)) {
                                ((ScheduledExecutorService) ntiVar.c).schedule(new c0i(skiVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                skiVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            skiVar.c("Unable to bind to service", e);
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
                    skiVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                skiVar = this;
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
        jt2.m().v((Context) this.f.b, this);
        t50 t50Var = new t50(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((joi) it.next()).c(t50Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((joi) sparseArray.valueAt(i)).c(t50Var);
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
            jt2.m().v((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new hzg(this, iBinder, (byte) 19));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new c0i(this, (byte) 2));
    }
}
