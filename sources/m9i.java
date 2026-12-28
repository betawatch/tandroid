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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m9i implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public uyh c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ iii f;

    public m9i(iii iiiVar) {
        this.f = iiiVar;
        gh9 gh9Var = new gh9(Looper.getMainLooper(), new h7i(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(gh9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(edi ediVar) {
        Throwable th;
        m9i m9iVar;
        i75 A;
        iii iiiVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(ediVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(ediVar);
                        ((ScheduledExecutorService) this.f.c).execute(new uoh(this, (byte) 1));
                        return true;
                    }
                    this.d.add(ediVar);
                    dvh.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        A = i75.A();
                        iiiVar = this.f;
                        try {
                            context = (Context) iiiVar.b;
                            m9iVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            m9iVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        m9iVar = this;
                    }
                    try {
                        try {
                            if (A.R(context, context.getClass().getName(), intent, m9iVar, 1)) {
                                ((ScheduledExecutorService) iiiVar.c).schedule(new uoh(m9iVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                m9iVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            m9iVar.c("Unable to bind to service", e);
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
                    m9iVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                m9iVar = this;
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
        i75.A().Q((Context) this.f.b, this);
        y50 y50Var = new y50(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((edi) it.next()).c(y50Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((edi) sparseArray.valueAt(i)).c(y50Var);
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
            i75.A().Q((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new zng(this, iBinder, (byte) 19));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new uoh(this, (byte) 2));
    }
}
