// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class tv9 extends wd6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public ax9 O;
    public boolean P;
    public ov9 Q;
    public long R;
    public long S;
    public long T;
    public zw9 U;
    public sv9 V;
    public volatile int W;
    public volatile int X;
    public yd6 Y;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(zw9 zw9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            tv9 tv9Var = (tv9) arrayList3.get(i);
            if (tv9Var.U == zw9Var) {
                tv9Var.V = new sv9(tv9Var, zw9Var);
            }
            ax9 ax9Var = tv9Var.O;
            if (ax9Var != null) {
                arrayList.add(ax9Var);
                arrayList2.add(tv9Var.V);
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
        pv9 pv9Var = new pv9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ax9) arrayList.get(i2)).l((zw9) arrayList2.get(i2), pv9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            ax9 ax9Var2 = (ax9) arrayList4.get(i3);
            ax9Var2.getClass();
            if (!ax9Var2.b.post(new tw9(ax9Var2, pv9Var, (byte) 1))) {
                pv9Var.run();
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
        ue4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        ov9 ov9Var = new ov9(this, (byte) 0);
        this.Q = ov9Var;
        ol.e3(ov9Var, elapsedRealtime);
    }

    public final void L(zw9 zw9Var) {
        if (this.U != zw9Var) {
            this.U = zw9Var;
            sv9 sv9Var = zw9Var != null ? new sv9(this, zw9Var) : null;
            this.V = sv9Var;
            ax9 ax9Var = this.O;
            if (ax9Var != null) {
                ax9Var.l(sv9Var, null);
            }
        }
    }

    @Override // wd6
    public final void a() {
        ax9 ax9Var = this.O;
        if (ax9Var != null) {
            ax9Var.b.post(new ut(ax9Var, this.H, (byte) 5));
        }
    }

    @Override // wd6
    public final void d() {
        L(null);
    }

    @Override // wd6
    public final boolean q() {
        return true;
    }

    @Override // wd6
    public final void t() {
        ov9 ov9Var = this.Q;
        if (ov9Var != null) {
            ol.r(ov9Var);
            this.Q = null;
        }
        byte b = 0;
        this.P = false;
        ax9 ax9Var = this.O;
        if (ax9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(ax9Var);
            qv9 qv9Var = new qv9(ax9Var, b);
            if (!ax9Var.b.post(new tw9(ax9Var, qv9Var, (byte) 1))) {
                qv9Var.run();
            }
        }
        Z.remove(this);
    }

    @Override // wd6
    public final void v() {
        if (this.R == 0 || SystemClock.elapsedRealtime() - this.T < 60000) {
            return;
        }
        this.R = 0L;
        this.S = 0L;
    }

    @Override // wd6
    public final void w(TLRPC.TL_error tL_error) {
        ol.d3(new zo9(this, tL_error, (byte) 14));
    }

    @Override // wd6
    public final void x() {
        K();
    }

    @Override // wd6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        ol.d3(new ov9(this, (byte) 1));
    }

    @Override // wd6
    public final void z(boolean z) {
        ax9 ax9Var = this.O;
        if (ax9Var != null) {
            ax9Var.k(z);
        }
    }
}
