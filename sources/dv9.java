// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class dv9 extends dd6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public lw9 O;
    public boolean P;
    public yu9 Q;
    public long R;
    public long S;
    public long T;
    public kw9 U;
    public cv9 V;
    public volatile int W;
    public volatile int X;
    public fd6 Y;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(kw9 kw9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            dv9 dv9Var = (dv9) arrayList3.get(i);
            if (dv9Var.U == kw9Var) {
                dv9Var.V = new cv9(dv9Var, kw9Var);
            }
            lw9 lw9Var = dv9Var.O;
            if (lw9Var != null) {
                arrayList.add(lw9Var);
                arrayList2.add(dv9Var.V);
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
        zu9 zu9Var = new zu9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((lw9) arrayList.get(i2)).l((kw9) arrayList2.get(i2), zu9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            lw9 lw9Var2 = (lw9) arrayList4.get(i3);
            lw9Var2.getClass();
            if (!lw9Var2.b.post(new ew9(lw9Var2, zu9Var, (byte) 1))) {
                zu9Var.run();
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
        ae4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        yu9 yu9Var = new yu9(this, (byte) 0);
        this.Q = yu9Var;
        gl.e3(yu9Var, elapsedRealtime);
    }

    public final void L(kw9 kw9Var) {
        if (this.U != kw9Var) {
            this.U = kw9Var;
            cv9 cv9Var = kw9Var != null ? new cv9(this, kw9Var) : null;
            this.V = cv9Var;
            lw9 lw9Var = this.O;
            if (lw9Var != null) {
                lw9Var.l(cv9Var, null);
            }
        }
    }

    @Override // dd6
    public final void a() {
        lw9 lw9Var = this.O;
        if (lw9Var != null) {
            lw9Var.b.post(new gt(lw9Var, this.H, (byte) 5));
        }
    }

    @Override // dd6
    public final void d() {
        L(null);
    }

    @Override // dd6
    public final boolean q() {
        return true;
    }

    @Override // dd6
    public final void t() {
        yu9 yu9Var = this.Q;
        if (yu9Var != null) {
            gl.r(yu9Var);
            this.Q = null;
        }
        byte b = 0;
        this.P = false;
        lw9 lw9Var = this.O;
        if (lw9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(lw9Var);
            av9 av9Var = new av9(lw9Var, b);
            if (!lw9Var.b.post(new ew9(lw9Var, av9Var, (byte) 1))) {
                av9Var.run();
            }
        }
        Z.remove(this);
    }

    @Override // dd6
    public final void v() {
        if (this.R == 0 || SystemClock.elapsedRealtime() - this.T < 60000) {
            return;
        }
        this.R = 0L;
        this.S = 0L;
    }

    @Override // dd6
    public final void w(TLRPC.TL_error tL_error) {
        gl.d3(new iq9(this, tL_error, (byte) 13));
    }

    @Override // dd6
    public final void x() {
        K();
    }

    @Override // dd6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        gl.d3(new yu9(this, (byte) 1));
    }

    @Override // dd6
    public final void z(boolean z) {
        lw9 lw9Var = this.O;
        if (lw9Var != null) {
            lw9Var.k(z);
        }
    }
}
