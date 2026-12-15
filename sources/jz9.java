// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class jz9 extends qg6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public p0a O;
    public boolean P;
    public ez9 Q;
    public long R;
    public long S;
    public long T;
    public o0a U;
    public iz9 V;
    public volatile int W;
    public volatile int X;
    public sg6 Y;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(o0a o0aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            jz9 jz9Var = (jz9) arrayList3.get(i);
            if (jz9Var.U == o0aVar) {
                jz9Var.V = new iz9(jz9Var, o0aVar);
            }
            p0a p0aVar = jz9Var.O;
            if (p0aVar != null) {
                arrayList.add(p0aVar);
                arrayList2.add(jz9Var.V);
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
        fz9 fz9Var = new fz9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((p0a) arrayList.get(i2)).l((o0a) arrayList2.get(i2), fz9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            p0a p0aVar2 = (p0a) arrayList4.get(i3);
            p0aVar2.getClass();
            if (!p0aVar2.b.post(new i0a(p0aVar2, fz9Var, (byte) 1))) {
                fz9Var.run();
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
        cg4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        ez9 ez9Var = new ez9(this, (byte) 0);
        this.Q = ez9Var;
        bm.g3(ez9Var, elapsedRealtime);
    }

    public final void L(o0a o0aVar) {
        if (this.U != o0aVar) {
            this.U = o0aVar;
            iz9 iz9Var = o0aVar != null ? new iz9(this, o0aVar) : null;
            this.V = iz9Var;
            p0a p0aVar = this.O;
            if (p0aVar != null) {
                p0aVar.l(iz9Var, null);
            }
        }
    }

    @Override // qg6
    public final void a() {
        p0a p0aVar = this.O;
        if (p0aVar != null) {
            p0aVar.b.post(new gu(p0aVar, this.H, (byte) 5));
        }
    }

    @Override // qg6
    public final void d() {
        L(null);
    }

    @Override // qg6
    public final boolean q() {
        return true;
    }

    @Override // qg6
    public final void t() {
        ez9 ez9Var = this.Q;
        if (ez9Var != null) {
            bm.r(ez9Var);
            this.Q = null;
        }
        byte b = 0;
        this.P = false;
        p0a p0aVar = this.O;
        if (p0aVar != null) {
            this.O = null;
            this.V = null;
            a0.add(p0aVar);
            gz9 gz9Var = new gz9(p0aVar, b);
            if (!p0aVar.b.post(new i0a(p0aVar, gz9Var, (byte) 1))) {
                gz9Var.run();
            }
        }
        Z.remove(this);
    }

    @Override // qg6
    public final void v() {
        if (this.R == 0 || SystemClock.elapsedRealtime() - this.T < 60000) {
            return;
        }
        this.R = 0L;
        this.S = 0L;
    }

    @Override // qg6
    public final void w(TLRPC.TL_error tL_error) {
        bm.f3(new uy9((Object) this, (Object) tL_error, (byte) 3));
    }

    @Override // qg6
    public final void x() {
        K();
    }

    @Override // qg6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        bm.f3(new ez9(this, (byte) 1));
    }

    @Override // qg6
    public final void z(boolean z) {
        p0a p0aVar = this.O;
        if (p0aVar != null) {
            p0aVar.k(z);
        }
    }
}
