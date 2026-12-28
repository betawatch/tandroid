// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ty9 extends sg6 {
    public static final ArrayList c0 = new ArrayList();
    public static final ArrayList d0 = new ArrayList();
    public wz9 R;
    public boolean S;
    public py9 T;
    public long U;
    public long V;
    public long W;
    public vz9 X;
    public sy9 Y;
    public volatile int Z;
    public volatile int a0;
    public ug6 b0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(vz9 vz9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = c0;
            if (i >= arrayList3.size()) {
                break;
            }
            ty9 ty9Var = (ty9) arrayList3.get(i);
            if (ty9Var.X == vz9Var) {
                ty9Var.Y = new sy9(ty9Var, vz9Var);
            }
            wz9 wz9Var = ty9Var.R;
            if (wz9Var != null) {
                arrayList.add(wz9Var);
                arrayList2.add(ty9Var.Y);
            }
            i++;
        }
        ArrayList arrayList4 = new ArrayList(d0);
        int size = arrayList4.size() + arrayList.size();
        if (size == 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        qy9 qy9Var = new qy9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((wz9) arrayList.get(i2)).l((vz9) arrayList2.get(i2), qy9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            wz9 wz9Var2 = (wz9) arrayList4.get(i3);
            wz9Var2.getClass();
            if (!wz9Var2.b.post(new pz9(wz9Var2, qy9Var, (byte) 1))) {
                qy9Var.run();
            }
        }
    }

    public final void J() {
        if (this.w) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.U;
        long min = j == 0 ? 4000L : Math.min(j << 1, 60000L);
        this.U = min;
        this.V = min + elapsedRealtime;
        this.W = elapsedRealtime;
        n();
    }

    public final void K() {
        if (this.w) {
            return;
        }
        this.S = true;
        if (this.T != null || this.I) {
            return;
        }
        long elapsedRealtime = this.V - SystemClock.elapsedRealtime();
        if (elapsedRealtime <= 0) {
            J();
            return;
        }
        tg4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        py9 py9Var = new py9(this, (byte) 0);
        this.T = py9Var;
        nm.i3(py9Var, elapsedRealtime);
    }

    public final void L(vz9 vz9Var) {
        if (this.X != vz9Var) {
            this.X = vz9Var;
            sy9 sy9Var = vz9Var != null ? new sy9(this, vz9Var) : null;
            this.Y = sy9Var;
            wz9 wz9Var = this.R;
            if (wz9Var != null) {
                wz9Var.l(sy9Var, null);
            }
        }
    }

    @Override // sg6
    public final void a() {
        wz9 wz9Var = this.R;
        if (wz9Var != null) {
            wz9Var.b.post(new su(wz9Var, this.K, (byte) 6));
        }
    }

    @Override // sg6
    public final void d() {
        L(null);
    }

    @Override // sg6
    public final boolean q() {
        return true;
    }

    @Override // sg6
    public final void t() {
        py9 py9Var = this.T;
        if (py9Var != null) {
            nm.r(py9Var);
            this.T = null;
        }
        byte b = 0;
        this.S = false;
        wz9 wz9Var = this.R;
        if (wz9Var != null) {
            this.R = null;
            this.Y = null;
            d0.add(wz9Var);
            ry9 ry9Var = new ry9(wz9Var, b);
            if (!wz9Var.b.post(new pz9(wz9Var, ry9Var, (byte) 1))) {
                ry9Var.run();
            }
        }
        c0.remove(this);
    }

    @Override // sg6
    public final void v() {
        if (this.U == 0 || SystemClock.elapsedRealtime() - this.W < 60000) {
            return;
        }
        this.U = 0L;
        this.V = 0L;
    }

    @Override // sg6
    public final void w(TLRPC.TL_error tL_error) {
        nm.h3(new or9(this, tL_error, (byte) 15));
    }

    @Override // sg6
    public final void x() {
        K();
    }

    @Override // sg6
    public final void y(vxb vxbVar, boolean z) {
        nm.h3(new py9(this, (byte) 1));
    }

    @Override // sg6
    public final void z(boolean z) {
        wz9 wz9Var = this.R;
        if (wz9Var != null) {
            wz9Var.k(z);
        }
    }
}
