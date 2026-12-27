// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import org.telegram.utils.twidget.n;
import org.telegram.utils.twidget.o;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class j6f implements ServiceConnection, IBinder.DeathRecipient {
    public final /* synthetic */ x H;
    public final int a;
    public final boolean b;
    public final boolean c;
    public volatile kx5 d;
    public int e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public long s;
    public volatile int w;
    public final long x = SystemClock.uptimeMillis();
    public final e6f y = new e6f(this, (byte) 1);

    public j6f(x xVar, int i, boolean z, boolean z2) {
        this.H = xVar;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.H.r(this, "died");
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        this.H.r(this, "died");
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        this.H.r(this, "no binding");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [kx5] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jx5 jx5Var;
        synchronized (this.H.a) {
            if (this.n) {
                return;
            }
            try {
                iBinder.linkToDeath(this, 0);
                int i = n.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("org.telegram.utils.twidget.IWidgetEngine");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof kx5)) {
                    jx5 jx5Var2 = new jx5();
                    jx5Var2.a = iBinder;
                    jx5Var = jx5Var2;
                } else {
                    jx5Var = (kx5) queryLocalInterface;
                }
                try {
                    try {
                        jx5Var.v(o.b());
                        this.d = jx5Var;
                        if (z31.a) {
                            StringBuilder sb = new StringBuilder("process ");
                            sb.append(this.a);
                            sb.append(" up in ");
                            sb.append(SystemClock.uptimeMillis() - this.x);
                            sb.append(" ms");
                            sb.append(this.b ? " (app zygote)" : "");
                            Log.d("WidgetEngine", sb.toString());
                        }
                        if (this.r) {
                            try {
                                jx5Var.L();
                            } catch (RemoteException unused) {
                            }
                        }
                        this.H.a.notifyAll();
                    } catch (RuntimeException e) {
                        String message = e.getMessage();
                        if (message != null && message.startsWith("Widget engine: libtwidget did not load")) {
                            this.H.t("Widget engine: libtwidget did not load", message);
                        }
                        this.H.p(this);
                    }
                } catch (RemoteException unused2) {
                }
            } catch (RemoteException unused3) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.H.r(this, "died");
    }
}
