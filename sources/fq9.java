// default package

import android.os.SystemClock;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class fq9 extends gb6 {
    public static final ArrayList c0 = new ArrayList();
    public static final ArrayList d0 = new ArrayList();
    public ir9 R;
    public boolean S;
    public bq9 T;
    public long U;
    public long V;
    public long W;
    public hr9 X;
    public eq9 Y;
    public volatile int Z;
    public volatile int a0;
    public ib6 b0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(hr9 hr9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = c0;
            if (i >= arrayList3.size()) {
                break;
            }
            fq9 fq9Var = (fq9) arrayList3.get(i);
            if (fq9Var.X == hr9Var) {
                fq9Var.Y = new eq9(fq9Var, hr9Var);
            }
            ir9 ir9Var = fq9Var.R;
            if (ir9Var != null) {
                arrayList.add(ir9Var);
                arrayList2.add(fq9Var.Y);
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
        cq9 cq9Var = new cq9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ir9) arrayList.get(i2)).l((hr9) arrayList2.get(i2), cq9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            ir9 ir9Var2 = (ir9) arrayList4.get(i3);
            ir9Var2.getClass();
            if (!ir9Var2.b.post(new br9(ir9Var2, cq9Var, (byte) 1))) {
                cq9Var.run();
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
        xc4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        bq9 bq9Var = new bq9(this, (byte) 0);
        this.T = bq9Var;
        pm.i3(bq9Var, elapsedRealtime);
    }

    public final void L(hr9 hr9Var) {
        if (this.X != hr9Var) {
            this.X = hr9Var;
            eq9 eq9Var = hr9Var != null ? new eq9(this, hr9Var) : null;
            this.Y = eq9Var;
            ir9 ir9Var = this.R;
            if (ir9Var != null) {
                ir9Var.l(eq9Var, null);
            }
        }
    }

    @Override // gb6
    public final void a() {
        ir9 ir9Var = this.R;
        if (ir9Var != null) {
            ir9Var.b.post(new tu(ir9Var, this.K, (byte) 6));
        }
    }

    @Override // gb6
    public final void d() {
        L(null);
    }

    @Override // gb6
    public final boolean q() {
        return true;
    }

    @Override // gb6
    public final void t() {
        bq9 bq9Var = this.T;
        if (bq9Var != null) {
            pm.r(bq9Var);
            this.T = null;
        }
        byte b = 0;
        this.S = false;
        ir9 ir9Var = this.R;
        if (ir9Var != null) {
            this.R = null;
            this.Y = null;
            d0.add(ir9Var);
            dq9 dq9Var = new dq9(ir9Var, b);
            if (!ir9Var.b.post(new br9(ir9Var, dq9Var, (byte) 1))) {
                dq9Var.run();
            }
        }
        c0.remove(this);
    }

    @Override // gb6
    public final void v() {
        if (this.U == 0 || SystemClock.elapsedRealtime() - this.W < 60000) {
            return;
        }
        this.U = 0L;
        this.V = 0L;
    }

    @Override // gb6
    public final void w(bvb bvbVar) {
        pm.h3(new hf9(this, bvbVar, (byte) 20));
    }

    @Override // gb6
    public final void x() {
        K();
    }

    @Override // gb6
    public final void y(vpb vpbVar, boolean z) {
        pm.h3(new bq9(this, (byte) 1));
    }

    @Override // gb6
    public final void z(boolean z) {
        ir9 ir9Var = this.R;
        if (ir9Var != null) {
            ir9Var.k(z);
        }
    }
}
