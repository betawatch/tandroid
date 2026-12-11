// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ay9 extends rf6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public gz9 O;
    public boolean P;
    public vx9 Q;
    public long R;
    public long S;
    public long T;
    public fz9 U;
    public zx9 V;
    public volatile int W;
    public volatile int X;
    public tf6 Y;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(fz9 fz9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            ay9 ay9Var = (ay9) arrayList3.get(i);
            if (ay9Var.U == fz9Var) {
                ay9Var.V = new zx9(ay9Var, fz9Var);
            }
            gz9 gz9Var = ay9Var.O;
            if (gz9Var != null) {
                arrayList.add(gz9Var);
                arrayList2.add(ay9Var.V);
            }
            i++;
        }
        ArrayList arrayList4 = new ArrayList(a0);
        int size = arrayList4.size() + arrayList.size();
        if (size == 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        wx9 wx9Var = new wx9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((gz9) arrayList.get(i2)).l((fz9) arrayList2.get(i2), wx9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            gz9 gz9Var2 = (gz9) arrayList4.get(i3);
            gz9Var2.getClass();
            if (!gz9Var2.b.post(new zy9(gz9Var2, wx9Var, (byte) 1))) {
                wx9Var.run();
            }
        }
    }

    public final void J() {
        if (this.w) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.R;
        long min = j == 0 ? 4000L : Math.min(j << 1, 60000L);
        this.R = min;
        this.S = min + elapsedRealtime;
        this.T = elapsedRealtime;
        n();
    }

    public final void K() {
        if (this.w) {
            return;
        }
        this.P = true;
        if (this.Q != null || this.F) {
            return;
        }
        long elapsedRealtime = this.S - SystemClock.elapsedRealtime();
        if (elapsedRealtime <= 0) {
            J();
            return;
        }
        lf4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        vx9 vx9Var = new vx9(this, (byte) 0);
        this.Q = vx9Var;
        am.g3(vx9Var, elapsedRealtime);
    }

    public final void L(fz9 fz9Var) {
        if (this.U != fz9Var) {
            this.U = fz9Var;
            zx9 zx9Var = fz9Var != null ? new zx9(this, fz9Var) : null;
            this.V = zx9Var;
            gz9 gz9Var = this.O;
            if (gz9Var != null) {
                gz9Var.l(zx9Var, null);
            }
        }
    }

    @Override // rf6
    public final void a() {
        gz9 gz9Var = this.O;
        if (gz9Var != null) {
            gz9Var.b.post(new fu(gz9Var, this.H, (byte) 5));
        }
    }

    @Override // rf6
    public final void d() {
        L(null);
    }

    @Override // rf6
    public final boolean q() {
        return true;
    }

    @Override // rf6
    public final void t() {
        vx9 vx9Var = this.Q;
        if (vx9Var != null) {
            am.r(vx9Var);
            this.Q = null;
        }
        byte b = 0;
        this.P = false;
        gz9 gz9Var = this.O;
        if (gz9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(gz9Var);
            xx9 xx9Var = new xx9(gz9Var, b);
            if (!gz9Var.b.post(new zy9(gz9Var, xx9Var, (byte) 1))) {
                xx9Var.run();
            }
        }
        Z.remove(this);
    }

    @Override // rf6
    public final void v() {
        if (this.R == 0 || SystemClock.elapsedRealtime() - this.T < 60000) {
            return;
        }
        this.R = 0L;
        this.S = 0L;
    }

    @Override // rf6
    public final void w(TLRPC.TL_error tL_error) {
        am.f3(new nx9((Object) this, (Object) tL_error, (byte) 2));
    }

    @Override // rf6
    public final void x() {
        K();
    }

    @Override // rf6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        am.f3(new vx9(this, (byte) 1));
    }

    @Override // rf6
    public final void z(boolean z) {
        gz9 gz9Var = this.O;
        if (gz9Var != null) {
            gz9Var.k(z);
        }
    }
}
