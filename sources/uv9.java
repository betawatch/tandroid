// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class uv9 extends xd6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public bx9 O;
    public boolean P;
    public pv9 Q;
    public long R;
    public long S;
    public long T;
    public ax9 U;
    public tv9 V;
    public volatile int W;
    public volatile int X;
    public zd6 Y;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(ax9 ax9Var, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            uv9 uv9Var = (uv9) arrayList3.get(i);
            if (uv9Var.U == ax9Var) {
                uv9Var.V = new tv9(uv9Var, ax9Var);
            }
            bx9 bx9Var = uv9Var.O;
            if (bx9Var != null) {
                arrayList.add(bx9Var);
                arrayList2.add(uv9Var.V);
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
        qv9 qv9Var = new qv9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((bx9) arrayList.get(i2)).l((ax9) arrayList2.get(i2), qv9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            bx9 bx9Var2 = (bx9) arrayList4.get(i3);
            bx9Var2.getClass();
            if (!bx9Var2.b.post(new uw9(bx9Var2, qv9Var, (byte) 1))) {
                qv9Var.run();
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
        ve4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        pv9 pv9Var = new pv9(this, (byte) 0);
        this.Q = pv9Var;
        ol.e3(pv9Var, elapsedRealtime);
    }

    public final void L(ax9 ax9Var) {
        if (this.U != ax9Var) {
            this.U = ax9Var;
            tv9 tv9Var = ax9Var != null ? new tv9(this, ax9Var) : null;
            this.V = tv9Var;
            bx9 bx9Var = this.O;
            if (bx9Var != null) {
                bx9Var.l(tv9Var, null);
            }
        }
    }

    @Override // xd6
    public final void a() {
        bx9 bx9Var = this.O;
        if (bx9Var != null) {
            bx9Var.b.post(new ut(bx9Var, this.H, (byte) 5));
        }
    }

    @Override // xd6
    public final void d() {
        L(null);
    }

    @Override // xd6
    public final boolean q() {
        return true;
    }

    @Override // xd6
    public final void t() {
        pv9 pv9Var = this.Q;
        if (pv9Var != null) {
            ol.r(pv9Var);
            this.Q = null;
        }
        byte b = 0;
        this.P = false;
        bx9 bx9Var = this.O;
        if (bx9Var != null) {
            this.O = null;
            this.V = null;
            a0.add(bx9Var);
            rv9 rv9Var = new rv9(bx9Var, b);
            if (!bx9Var.b.post(new uw9(bx9Var, rv9Var, (byte) 1))) {
                rv9Var.run();
            }
        }
        Z.remove(this);
    }

    @Override // xd6
    public final void v() {
        if (this.R == 0 || SystemClock.elapsedRealtime() - this.T < 60000) {
            return;
        }
        this.R = 0L;
        this.S = 0L;
    }

    @Override // xd6
    public final void w(TLRPC.TL_error tL_error) {
        ol.d3(new ap9(this, tL_error, (byte) 14));
    }

    @Override // xd6
    public final void x() {
        K();
    }

    @Override // xd6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        ol.d3(new pv9(this, (byte) 1));
    }

    @Override // xd6
    public final void z(boolean z) {
        bx9 bx9Var = this.O;
        if (bx9Var != null) {
            bx9Var.k(z);
        }
    }
}
