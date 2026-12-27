// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class f7a extends wm6 {
    public static final ArrayList c0 = new ArrayList();
    public static final ArrayList d0 = new ArrayList();
    public m8a R;
    public boolean S;
    public a7a T;
    public long U;
    public long V;
    public long W;
    public l8a X;
    public e7a Y;
    public volatile int Z;
    public volatile int a0;
    public ym6 b0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(l8a l8aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = c0;
            if (i >= arrayList3.size()) {
                break;
            }
            f7a f7aVar = (f7a) arrayList3.get(i);
            if (f7aVar.X == l8aVar) {
                f7aVar.Y = new e7a(f7aVar, l8aVar);
            }
            m8a m8aVar = f7aVar.R;
            if (m8aVar != null) {
                arrayList.add(m8aVar);
                arrayList2.add(f7aVar.Y);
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
        b7a b7aVar = new b7a(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((m8a) arrayList.get(i2)).l((l8a) arrayList2.get(i2), b7aVar);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            m8a m8aVar2 = (m8a) arrayList4.get(i3);
            m8aVar2.getClass();
            if (!m8aVar2.b.post(new e8a(m8aVar2, b7aVar, (byte) 1))) {
                b7aVar.run();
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
        lk4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        a7a a7aVar = new a7a(this, (byte) 0);
        this.T = a7aVar;
        an.i3(a7aVar, elapsedRealtime);
    }

    public final void L(l8a l8aVar) {
        if (this.X != l8aVar) {
            this.X = l8aVar;
            e7a e7aVar = l8aVar != null ? new e7a(this, l8aVar) : null;
            this.Y = e7aVar;
            m8a m8aVar = this.R;
            if (m8aVar != null) {
                m8aVar.l(e7aVar, null);
            }
        }
    }

    @Override // wm6
    public final void a() {
        m8a m8aVar = this.R;
        if (m8aVar != null) {
            m8aVar.b.post(new gv(m8aVar, this.K, (byte) 6));
        }
    }

    @Override // wm6
    public final void d() {
        L(null);
    }

    @Override // wm6
    public final boolean q() {
        return true;
    }

    @Override // wm6
    public final void t() {
        a7a a7aVar = this.T;
        if (a7aVar != null) {
            an.r(a7aVar);
            this.T = null;
        }
        byte b = 0;
        this.S = false;
        m8a m8aVar = this.R;
        if (m8aVar != null) {
            this.R = null;
            this.Y = null;
            d0.add(m8aVar);
            c7a c7aVar = new c7a(m8aVar, b);
            if (!m8aVar.b.post(new e8a(m8aVar, c7aVar, (byte) 1))) {
                c7aVar.run();
            }
        }
        c0.remove(this);
    }

    @Override // wm6
    public final void v() {
        if (this.U == 0 || SystemClock.elapsedRealtime() - this.W < 60000) {
            return;
        }
        this.U = 0L;
        this.V = 0L;
    }

    @Override // wm6
    public final void w(TLRPC.TL_error tL_error) {
        an.h3(new wz9(this, tL_error, (byte) 15));
    }

    @Override // wm6
    public final void x() {
        K();
    }

    @Override // wm6
    public final void y(e1c e1cVar, boolean z) {
        an.h3(new a7a(this, (byte) 1));
    }

    @Override // wm6
    public final void z(boolean z) {
        m8a m8aVar = this.R;
        if (m8aVar != null) {
            m8aVar.k(z);
        }
    }
}
