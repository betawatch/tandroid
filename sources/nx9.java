// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class nx9 extends ne6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public uy9 O;
    public boolean P;
    public hx9 Q;
    public long R;
    public long S;
    public long T;
    public ty9 U;
    public mx9 V;
    public volatile int W;
    public volatile int X;
    public pe6 Y;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(ty9 ty9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            nx9 nx9Var = (nx9) arrayList3.get(i);
            if (nx9Var.U == ty9Var) {
                nx9Var.V = new mx9(nx9Var, ty9Var);
            }
            uy9 uy9Var = nx9Var.O;
            if (uy9Var != null) {
                arrayList.add(uy9Var);
                arrayList2.add(nx9Var.V);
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
        ix9 ix9Var = new ix9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((uy9) arrayList.get(i2)).l((ty9) arrayList2.get(i2), ix9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            uy9 uy9Var2 = (uy9) arrayList4.get(i3);
            uy9Var2.getClass();
            if (!uy9Var2.b.post(new ny9(uy9Var2, ix9Var, (byte) 1))) {
                ix9Var.run();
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
        if4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        hx9 hx9Var = new hx9(this, (byte) 0);
        this.Q = hx9Var;
        ul.f3(hx9Var, elapsedRealtime);
    }

    public final void L(ty9 ty9Var) {
        if (this.U != ty9Var) {
            this.U = ty9Var;
            mx9 mx9Var = ty9Var != null ? new mx9(this, ty9Var) : null;
            this.V = mx9Var;
            uy9 uy9Var = this.O;
            if (uy9Var != null) {
                uy9Var.l(mx9Var, null);
            }
        }
    }

    @Override // ne6
    public final void a() {
        uy9 uy9Var = this.O;
        if (uy9Var != null) {
            uy9Var.b.post(new au(uy9Var, this.H, (byte) 5));
        }
    }

    @Override // ne6
    public final void d() {
        L(null);
    }

    @Override // ne6
    public final boolean q() {
        return true;
    }

    @Override // ne6
    public final void t() {
        hx9 hx9Var = this.Q;
        if (hx9Var != null) {
            ul.r(hx9Var);
            this.Q = null;
        }
        byte b = 0;
        this.P = false;
        uy9 uy9Var = this.O;
        if (uy9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(uy9Var);
            jx9 jx9Var = new jx9(uy9Var, b);
            if (!uy9Var.b.post(new ny9(uy9Var, jx9Var, (byte) 1))) {
                jx9Var.run();
            }
        }
        Z.remove(this);
    }

    @Override // ne6
    public final void v() {
        if (this.R == 0 || SystemClock.elapsedRealtime() - this.T < 60000) {
            return;
        }
        this.R = 0L;
        this.S = 0L;
    }

    @Override // ne6
    public final void w(TLRPC.TL_error tL_error) {
        ul.e3(new si9(this, tL_error, (byte) 24));
    }

    @Override // ne6
    public final void x() {
        K();
    }

    @Override // ne6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        ul.e3(new hx9(this, (byte) 1));
    }

    @Override // ne6
    public final void z(boolean z) {
        uy9 uy9Var = this.O;
        if (uy9Var != null) {
            uy9Var.k(z);
        }
    }
}
