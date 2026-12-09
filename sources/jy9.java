// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jy9 extends sf6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public pz9 O;
    public boolean P;
    public ey9 Q;
    public long R;
    public long S;
    public long T;
    public oz9 U;
    public iy9 V;
    public volatile int W;
    public volatile int X;
    public uf6 Y;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(oz9 oz9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            jy9 jy9Var = (jy9) arrayList3.get(i);
            if (jy9Var.U == oz9Var) {
                jy9Var.V = new iy9(jy9Var, oz9Var);
            }
            pz9 pz9Var = jy9Var.O;
            if (pz9Var != null) {
                arrayList.add(pz9Var);
                arrayList2.add(jy9Var.V);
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
        fy9 fy9Var = new fy9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((pz9) arrayList.get(i2)).l((oz9) arrayList2.get(i2), fy9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            pz9 pz9Var2 = (pz9) arrayList4.get(i3);
            pz9Var2.getClass();
            if (!pz9Var2.b.post(new iz9(pz9Var2, fy9Var, (byte) 1))) {
                fy9Var.run();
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
        mf4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        ey9 ey9Var = new ey9(this, (byte) 0);
        this.Q = ey9Var;
        bm.g3(ey9Var, elapsedRealtime);
    }

    public final void L(oz9 oz9Var) {
        if (this.U != oz9Var) {
            this.U = oz9Var;
            iy9 iy9Var = oz9Var != null ? new iy9(this, oz9Var) : null;
            this.V = iy9Var;
            pz9 pz9Var = this.O;
            if (pz9Var != null) {
                pz9Var.l(iy9Var, null);
            }
        }
    }

    @Override // sf6
    public final void a() {
        pz9 pz9Var = this.O;
        if (pz9Var != null) {
            pz9Var.b.post(new fu(pz9Var, this.H, (byte) 5));
        }
    }

    @Override // sf6
    public final void d() {
        L(null);
    }

    @Override // sf6
    public final boolean q() {
        return true;
    }

    @Override // sf6
    public final void t() {
        ey9 ey9Var = this.Q;
        if (ey9Var != null) {
            bm.r(ey9Var);
            this.Q = null;
        }
        byte b = 0;
        this.P = false;
        pz9 pz9Var = this.O;
        if (pz9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(pz9Var);
            gy9 gy9Var = new gy9(pz9Var, b);
            if (!pz9Var.b.post(new iz9(pz9Var, gy9Var, (byte) 1))) {
                gy9Var.run();
            }
        }
        Z.remove(this);
    }

    @Override // sf6
    public final void v() {
        if (this.R == 0 || SystemClock.elapsedRealtime() - this.T < 60000) {
            return;
        }
        this.R = 0L;
        this.S = 0L;
    }

    @Override // sf6
    public final void w(TLRPC.TL_error tL_error) {
        bm.f3(new wx9((Object) this, (Object) tL_error, (byte) 2));
    }

    @Override // sf6
    public final void x() {
        K();
    }

    @Override // sf6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        bm.f3(new ey9(this, (byte) 1));
    }

    @Override // sf6
    public final void z(boolean z) {
        pz9 pz9Var = this.O;
        if (pz9Var != null) {
            pz9Var.k(z);
        }
    }
}
