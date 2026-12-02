// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ev9 extends cd6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public mw9 O;
    public boolean P;
    public zu9 Q;
    public long R;
    public long S;
    public long T;
    public lw9 U;
    public dv9 V;
    public volatile int W;
    public volatile int X;
    public ed6 Y;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(lw9 lw9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            ev9 ev9Var = (ev9) arrayList3.get(i);
            if (ev9Var.U == lw9Var) {
                ev9Var.V = new dv9(ev9Var, lw9Var);
            }
            mw9 mw9Var = ev9Var.O;
            if (mw9Var != null) {
                arrayList.add(mw9Var);
                arrayList2.add(ev9Var.V);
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
        av9 av9Var = new av9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((mw9) arrayList.get(i2)).l((lw9) arrayList2.get(i2), av9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            mw9 mw9Var2 = (mw9) arrayList4.get(i3);
            mw9Var2.getClass();
            if (!mw9Var2.b.post(new fw9(mw9Var2, av9Var, (byte) 1))) {
                av9Var.run();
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
        zd4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        zu9 zu9Var = new zu9(this, (byte) 0);
        this.Q = zu9Var;
        gl.e3(zu9Var, elapsedRealtime);
    }

    public final void L(lw9 lw9Var) {
        if (this.U != lw9Var) {
            this.U = lw9Var;
            dv9 dv9Var = lw9Var != null ? new dv9(this, lw9Var) : null;
            this.V = dv9Var;
            mw9 mw9Var = this.O;
            if (mw9Var != null) {
                mw9Var.l(dv9Var, null);
            }
        }
    }

    @Override // cd6
    public final void a() {
        mw9 mw9Var = this.O;
        if (mw9Var != null) {
            mw9Var.b.post(new gt(mw9Var, this.H, (byte) 5));
        }
    }

    @Override // cd6
    public final void d() {
        L(null);
    }

    @Override // cd6
    public final boolean q() {
        return true;
    }

    @Override // cd6
    public final void t() {
        zu9 zu9Var = this.Q;
        if (zu9Var != null) {
            gl.r(zu9Var);
            this.Q = null;
        }
        byte b = 0;
        this.P = false;
        mw9 mw9Var = this.O;
        if (mw9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(mw9Var);
            bv9 bv9Var = new bv9(mw9Var, b);
            if (!mw9Var.b.post(new fw9(mw9Var, bv9Var, (byte) 1))) {
                bv9Var.run();
            }
        }
        Z.remove(this);
    }

    @Override // cd6
    public final void v() {
        if (this.R == 0 || SystemClock.elapsedRealtime() - this.T < 60000) {
            return;
        }
        this.R = 0L;
        this.S = 0L;
    }

    @Override // cd6
    public final void w(TLRPC.TL_error tL_error) {
        gl.d3(new ko9(this, tL_error, (byte) 14));
    }

    @Override // cd6
    public final void x() {
        K();
    }

    @Override // cd6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        gl.d3(new zu9(this, (byte) 1));
    }

    @Override // cd6
    public final void z(boolean z) {
        mw9 mw9Var = this.O;
        if (mw9Var != null) {
            mw9Var.k(z);
        }
    }
}
