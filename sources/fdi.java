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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fdi implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public dfi c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ cmi f;

    public fdi(cmi cmiVar) {
        this.f = cmiVar;
        yi9 yi9Var = new yi9(Looper.getMainLooper(), new abi(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(yi9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(ygi ygiVar) {
        Throwable th;
        fdi fdiVar;
        j75 A;
        cmi cmiVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(ygiVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(ygiVar);
                        ((ScheduledExecutorService) this.f.c).execute(new osh(this, (byte) 1));
                        return true;
                    }
                    this.d.add(ygiVar);
                    ryh.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        A = j75.A();
                        cmiVar = this.f;
                        try {
                            context = (Context) cmiVar.b;
                            fdiVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            fdiVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        fdiVar = this;
                    }
                    try {
                        try {
                            if (A.R(context, context.getClass().getName(), intent, fdiVar, 1)) {
                                ((ScheduledExecutorService) cmiVar.c).schedule(new osh(fdiVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                fdiVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            fdiVar.c("Unable to bind to service", e);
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
                    fdiVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                fdiVar = this;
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
        j75.A().Q((Context) this.f.b, this);
        y50 y50Var = new y50(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((ygi) it.next()).c(y50Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((ygi) sparseArray.valueAt(i)).c(y50Var);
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
            j75.A().Q((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new trg(this, iBinder, (byte) 19));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new osh(this, (byte) 2));
    }
}
