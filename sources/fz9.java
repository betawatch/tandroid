// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class fz9 extends ng6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public l0a O;
    public boolean P;
    public az9 Q;
    public long R;
    public long S;
    public long T;
    public k0a U;
    public ez9 V;
    public volatile int W;
    public volatile int X;
    public pg6 Y;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(k0a k0aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            fz9 fz9Var = (fz9) arrayList3.get(i);
            if (fz9Var.U == k0aVar) {
                fz9Var.V = new ez9(fz9Var, k0aVar);
            }
            l0a l0aVar = fz9Var.O;
            if (l0aVar != null) {
                arrayList.add(l0aVar);
                arrayList2.add(fz9Var.V);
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
        bz9 bz9Var = new bz9(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((l0a) arrayList.get(i2)).l((k0a) arrayList2.get(i2), bz9Var);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            l0a l0aVar2 = (l0a) arrayList4.get(i3);
            l0aVar2.getClass();
            if (!l0aVar2.b.post(new e0a(l0aVar2, bz9Var, (byte) 1))) {
                bz9Var.run();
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
        zf4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        az9 az9Var = new az9(this, (byte) 0);
        this.Q = az9Var;
        bm.g3(az9Var, elapsedRealtime);
    }

    public final void L(k0a k0aVar) {
        if (this.U != k0aVar) {
            this.U = k0aVar;
            ez9 ez9Var = k0aVar != null ? new ez9(this, k0aVar) : null;
            this.V = ez9Var;
            l0a l0aVar = this.O;
            if (l0aVar != null) {
                l0aVar.l(ez9Var, null);
            }
        }
    }

    @Override // ng6
    public final void a() {
        l0a l0aVar = this.O;
        if (l0aVar != null) {
            l0aVar.b.post(new gu(l0aVar, this.H, (byte) 5));
        }
    }

    @Override // ng6
    public final void d() {
        L(null);
    }

    @Override // ng6
    public final boolean q() {
        return true;
    }

    @Override // ng6
    public final void t() {
        az9 az9Var = this.Q;
        if (az9Var != null) {
            bm.r(az9Var);
            this.Q = null;
        }
        byte b = 0;
        this.P = false;
        l0a l0aVar = this.O;
        if (l0aVar != null) {
            this.O = null;
            this.V = null;
            a0.add(l0aVar);
            cz9 cz9Var = new cz9(l0aVar, b);
            if (!l0aVar.b.post(new e0a(l0aVar, cz9Var, (byte) 1))) {
                cz9Var.run();
            }
        }
        Z.remove(this);
    }

    @Override // ng6
    public final void v() {
        if (this.R == 0 || SystemClock.elapsedRealtime() - this.T < 60000) {
            return;
        }
        this.R = 0L;
        this.S = 0L;
    }

    @Override // ng6
    public final void w(TLRPC.TL_error tL_error) {
        bm.f3(new ty9((Object) this, (Object) tL_error, (byte) 2));
    }

    @Override // ng6
    public final void x() {
        K();
    }

    @Override // ng6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        bm.f3(new az9(this, (byte) 1));
    }

    @Override // ng6
    public final void z(boolean z) {
        l0a l0aVar = this.O;
        if (l0aVar != null) {
            l0aVar.k(z);
        }
    }
}
