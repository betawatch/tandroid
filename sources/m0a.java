// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class m0a extends wg6 {
    public static final ArrayList c0 = new ArrayList();
    public static final ArrayList d0 = new ArrayList();
    public p1a R;
    public boolean S;
    public i0a T;
    public long U;
    public long V;
    public long W;
    public o1a X;
    public l0a Y;
    public volatile int Z;
    public volatile int a0;
    public yg6 b0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(o1a o1aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = c0;
            if (i >= arrayList3.size()) {
                break;
            }
            m0a m0aVar = (m0a) arrayList3.get(i);
            if (m0aVar.X == o1aVar) {
                m0aVar.Y = new l0a(m0aVar, o1aVar);
            }
            p1a p1aVar = m0aVar.R;
            if (p1aVar != null) {
                arrayList.add(p1aVar);
                arrayList2.add(m0aVar.Y);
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
        j0a j0aVar = new j0a(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((p1a) arrayList.get(i2)).l((o1a) arrayList2.get(i2), j0aVar);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            p1a p1aVar2 = (p1a) arrayList4.get(i3);
            p1aVar2.getClass();
            if (!p1aVar2.b.post(new i1a(p1aVar2, j0aVar, (byte) 1))) {
                j0aVar.run();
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
        ug4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        i0a i0aVar = new i0a(this, (byte) 0);
        this.T = i0aVar;
        nm.i3(i0aVar, elapsedRealtime);
    }

    public final void L(o1a o1aVar) {
        if (this.X != o1aVar) {
            this.X = o1aVar;
            l0a l0aVar = o1aVar != null ? new l0a(this, o1aVar) : null;
            this.Y = l0aVar;
            p1a p1aVar = this.R;
            if (p1aVar != null) {
                p1aVar.l(l0aVar, null);
            }
        }
    }

    @Override // wg6
    public final void a() {
        p1a p1aVar = this.R;
        if (p1aVar != null) {
            p1aVar.b.post(new su(p1aVar, this.K, (byte) 6));
        }
    }

    @Override // wg6
    public final void d() {
        L(null);
    }

    @Override // wg6
    public final boolean q() {
        return true;
    }

    @Override // wg6
    public final void t() {
        i0a i0aVar = this.T;
        if (i0aVar != null) {
            nm.r(i0aVar);
            this.T = null;
        }
        byte b = 0;
        this.S = false;
        p1a p1aVar = this.R;
        if (p1aVar != null) {
            this.R = null;
            this.Y = null;
            d0.add(p1aVar);
            k0a k0aVar = new k0a(p1aVar, b);
            if (!p1aVar.b.post(new i1a(p1aVar, k0aVar, (byte) 1))) {
                k0aVar.run();
            }
        }
        c0.remove(this);
    }

    @Override // wg6
    public final void v() {
        if (this.U == 0 || SystemClock.elapsedRealtime() - this.W < 60000) {
            return;
        }
        this.U = 0L;
        this.V = 0L;
    }

    @Override // wg6
    public final void w(TLRPC.TL_error tL_error) {
        nm.h3(new po9(this, tL_error, (byte) 20));
    }

    @Override // wg6
    public final void x() {
        K();
    }

    @Override // wg6
    public final void y(d0c d0cVar, boolean z) {
        nm.h3(new i0a(this, (byte) 1));
    }

    @Override // wg6
    public final void z(boolean z) {
        p1a p1aVar = this.R;
        if (p1aVar != null) {
            p1aVar.k(z);
        }
    }
}
