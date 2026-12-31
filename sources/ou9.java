// default package

import android.os.SystemClock;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ou9 extends id6 {
    public static final ArrayList c0 = new ArrayList();
    public static final ArrayList d0 = new ArrayList();
    public qv9 R;
    public boolean S;
    public ku9 T;
    public long U;
    public long V;
    public long W;
    public pv9 X;
    public nu9 Y;
    public volatile int Z;
    public volatile int a0;
    public kd6 b0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(pv9 pv9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = c0;
            if (i >= arrayList3.size()) {
                break;
            }
            ou9 ou9Var = (ou9) arrayList3.get(i);
            if (ou9Var.X == pv9Var) {
                ou9Var.Y = new nu9(ou9Var, pv9Var);
            }
            qv9 qv9Var = ou9Var.R;
            if (qv9Var != null) {
                arrayList.add(qv9Var);
                arrayList2.add(ou9Var.Y);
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
        lu9 lu9Var = new lu9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((qv9) arrayList.get(i2)).l((pv9) arrayList2.get(i2), lu9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            qv9 qv9Var2 = (qv9) arrayList4.get(i3);
            qv9Var2.getClass();
            if (!qv9Var2.b.post(new jv9(qv9Var2, lu9Var, (byte) 1))) {
                lu9Var.run();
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
        qe4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        ku9 ku9Var = new ku9(this, (byte) 0);
        this.T = ku9Var;
        pm.i3(ku9Var, elapsedRealtime);
    }

    public final void L(pv9 pv9Var) {
        if (this.X != pv9Var) {
            this.X = pv9Var;
            nu9 nu9Var = pv9Var != null ? new nu9(this, pv9Var) : null;
            this.Y = nu9Var;
            qv9 qv9Var = this.R;
            if (qv9Var != null) {
                qv9Var.l(nu9Var, null);
            }
        }
    }

    @Override // id6
    public final void a() {
        qv9 qv9Var = this.R;
        if (qv9Var != null) {
            qv9Var.b.post(new tu(qv9Var, this.K, (byte) 6));
        }
    }

    @Override // id6
    public final void d() {
        L(null);
    }

    @Override // id6
    public final boolean q() {
        return true;
    }

    @Override // id6
    public final void t() {
        ku9 ku9Var = this.T;
        if (ku9Var != null) {
            pm.r(ku9Var);
            this.T = null;
        }
        byte b = 0;
        this.S = false;
        qv9 qv9Var = this.R;
        if (qv9Var != null) {
            this.R = null;
            this.Y = null;
            d0.add(qv9Var);
            mu9 mu9Var = new mu9(qv9Var, b);
            if (!qv9Var.b.post(new jv9(qv9Var, mu9Var, (byte) 1))) {
                mu9Var.run();
            }
        }
        c0.remove(this);
    }

    @Override // id6
    public final void v() {
        if (this.U == 0 || SystemClock.elapsedRealtime() - this.W < 60000) {
            return;
        }
        this.U = 0L;
        this.V = 0L;
    }

    @Override // id6
    public final void w(jxb jxbVar) {
        pm.h3(new cj9(this, jxbVar, (byte) 20));
    }

    @Override // id6
    public final void x() {
        K();
    }

    @Override // id6
    public final void y(nub nubVar, boolean z) {
        pm.h3(new ku9(this, (byte) 1));
    }

    @Override // id6
    public final void z(boolean z) {
        qv9 qv9Var = this.R;
        if (qv9Var != null) {
            qv9Var.k(z);
        }
    }
}
