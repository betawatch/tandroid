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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class thf implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public pob c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ pqf f;

    public thf(pqf pqfVar) {
        this.f = pqfVar;
        ud9 ud9Var = new ud9(Looper.getMainLooper(), new nff(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(ud9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(llf llfVar) {
        Throwable th;
        thf thfVar;
        m25 N;
        pqf pqfVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(llfVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(llfVar);
                        ((ScheduledExecutorService) this.f.c).execute(new cxe(this, (byte) 1));
                        return true;
                    }
                    this.d.add(llfVar);
                    w1f.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        N = m25.N();
                        pqfVar = this.f;
                        try {
                            context = (Context) pqfVar.b;
                            thfVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            thfVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        thfVar = this;
                    }
                    try {
                        try {
                            if (N.S(context, context.getClass().getName(), intent, thfVar, 1)) {
                                ((ScheduledExecutorService) pqfVar.c).schedule(new cxe(thfVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                thfVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            thfVar.c("Unable to bind to service", e);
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
                    thfVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                thfVar = this;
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
        m25.N().Q((Context) this.f.b, this);
        f40 f40Var = new f40(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((llf) it.next()).c(f40Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((llf) sparseArray.valueAt(i)).c(f40Var);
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
            m25.N().Q((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new wu4(this, iBinder, (byte) 21));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new cxe(this, (byte) 2));
    }
}
