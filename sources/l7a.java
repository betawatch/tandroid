// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class l7a extends cn6 {
    public static final ArrayList c0 = new ArrayList();
    public static final ArrayList d0 = new ArrayList();
    public s8a R;
    public boolean S;
    public g7a T;
    public long U;
    public long V;
    public long W;
    public r8a X;
    public k7a Y;
    public volatile int Z;
    public volatile int a0;
    public en6 b0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(r8a r8aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = c0;
            if (i >= arrayList3.size()) {
                break;
            }
            l7a l7aVar = (l7a) arrayList3.get(i);
            if (l7aVar.X == r8aVar) {
                l7aVar.Y = new k7a(l7aVar, r8aVar);
            }
            s8a s8aVar = l7aVar.R;
            if (s8aVar != null) {
                arrayList.add(s8aVar);
                arrayList2.add(l7aVar.Y);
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
        h7a h7aVar = new h7a(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((s8a) arrayList.get(i2)).l((r8a) arrayList2.get(i2), h7aVar);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            s8a s8aVar2 = (s8a) arrayList4.get(i3);
            s8aVar2.getClass();
            if (!s8aVar2.b.post(new k8a(s8aVar2, h7aVar, (byte) 1))) {
                h7aVar.run();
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
        rk4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        g7a g7aVar = new g7a(this, (byte) 0);
        this.T = g7aVar;
        cn.h3(g7aVar, elapsedRealtime);
    }

    public final void L(r8a r8aVar) {
        if (this.X != r8aVar) {
            this.X = r8aVar;
            k7a k7aVar = r8aVar != null ? new k7a(this, r8aVar) : null;
            this.Y = k7aVar;
            s8a s8aVar = this.R;
            if (s8aVar != null) {
                s8aVar.l(k7aVar, null);
            }
        }
    }

    @Override // cn6
    public final void a() {
        s8a s8aVar = this.R;
        if (s8aVar != null) {
            s8aVar.b.post(new iv(s8aVar, this.K, (byte) 6));
        }
    }

    @Override // cn6
    public final void d() {
        L(null);
    }

    @Override // cn6
    public final boolean q() {
        return true;
    }

    @Override // cn6
    public final void t() {
        g7a g7aVar = this.T;
        if (g7aVar != null) {
            cn.r(g7aVar);
            this.T = null;
        }
        byte b = 0;
        this.S = false;
        s8a s8aVar = this.R;
        if (s8aVar != null) {
            this.R = null;
            this.Y = null;
            d0.add(s8aVar);
            i7a i7aVar = new i7a(s8aVar, b);
            if (!s8aVar.b.post(new k8a(s8aVar, i7aVar, (byte) 1))) {
                i7aVar.run();
            }
        }
        c0.remove(this);
    }

    @Override // cn6
    public final void v() {
        if (this.U == 0 || SystemClock.elapsedRealtime() - this.W < 60000) {
            return;
        }
        this.U = 0L;
        this.V = 0L;
    }

    @Override // cn6
    public final void w(TLRPC.TL_error tL_error) {
        cn.g3(new qy9(this, tL_error, (byte) 16));
    }

    @Override // cn6
    public final void x() {
        K();
    }

    @Override // cn6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        cn.g3(new g7a(this, (byte) 1));
    }

    @Override // cn6
    public final void z(boolean z) {
        s8a s8aVar = this.R;
        if (s8aVar != null) {
            s8aVar.k(z);
        }
    }
}
