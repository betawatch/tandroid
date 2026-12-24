// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class l8a extends fn6 {
    public static final ArrayList c0 = new ArrayList();
    public static final ArrayList d0 = new ArrayList();
    public s9a R;
    public boolean S;
    public g8a T;
    public long U;
    public long V;
    public long W;
    public r9a X;
    public k8a Y;
    public volatile int Z;
    public volatile int a0;
    public hn6 b0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(r9a r9aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = c0;
            if (i >= arrayList3.size()) {
                break;
            }
            l8a l8aVar = (l8a) arrayList3.get(i);
            if (l8aVar.X == r9aVar) {
                l8aVar.Y = new k8a(l8aVar, r9aVar);
            }
            s9a s9aVar = l8aVar.R;
            if (s9aVar != null) {
                arrayList.add(s9aVar);
                arrayList2.add(l8aVar.Y);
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
        h8a h8aVar = new h8a(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((s9a) arrayList.get(i2)).l((r9a) arrayList2.get(i2), h8aVar);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            s9a s9aVar2 = (s9a) arrayList4.get(i3);
            s9aVar2.getClass();
            if (!s9aVar2.b.post(new k9a(s9aVar2, h8aVar, (byte) 1))) {
                h8aVar.run();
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
        tk4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
        g8a g8aVar = new g8a(this, (byte) 0);
        this.T = g8aVar;
        cn.h3(g8aVar, elapsedRealtime);
    }

    public final void L(r9a r9aVar) {
        if (this.X != r9aVar) {
            this.X = r9aVar;
            k8a k8aVar = r9aVar != null ? new k8a(this, r9aVar) : null;
            this.Y = k8aVar;
            s9a s9aVar = this.R;
            if (s9aVar != null) {
                s9aVar.l(k8aVar, null);
            }
        }
    }

    @Override // fn6
    public final void a() {
        s9a s9aVar = this.R;
        if (s9aVar != null) {
            s9aVar.b.post(new iv(s9aVar, this.K, (byte) 6));
        }
    }

    @Override // fn6
    public final void d() {
        L(null);
    }

    @Override // fn6
    public final boolean q() {
        return true;
    }

    @Override // fn6
    public final void t() {
        g8a g8aVar = this.T;
        if (g8aVar != null) {
            cn.r(g8aVar);
            this.T = null;
        }
        byte b = 0;
        this.S = false;
        s9a s9aVar = this.R;
        if (s9aVar != null) {
            this.R = null;
            this.Y = null;
            d0.add(s9aVar);
            i8a i8aVar = new i8a(s9aVar, b);
            if (!s9aVar.b.post(new k9a(s9aVar, i8aVar, (byte) 1))) {
                i8aVar.run();
            }
        }
        c0.remove(this);
    }

    @Override // fn6
    public final void v() {
        if (this.U == 0 || SystemClock.elapsedRealtime() - this.W < 60000) {
            return;
        }
        this.U = 0L;
        this.V = 0L;
    }

    @Override // fn6
    public final void w(TLRPC.TL_error tL_error) {
        cn.g3(new hw9(this, tL_error, (byte) 20));
    }

    @Override // fn6
    public final void x() {
        K();
    }

    @Override // fn6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        cn.g3(new g8a(this, (byte) 1));
    }

    @Override // fn6
    public final void z(boolean z) {
        s9a s9aVar = this.R;
        if (s9aVar != null) {
            s9aVar.k(z);
        }
    }
}
