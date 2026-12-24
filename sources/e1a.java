// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class e1a extends eh6 {
    public static final ArrayList Z = new ArrayList();
    public static final ArrayList a0 = new ArrayList();
    public k2a O;
    public boolean P;
    public z0a Q;
    public long R;
    public long S;
    public long T;
    public j2a U;
    public d1a V;
    public volatile int W;
    public volatile int X;
    public gh6 Y;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(j2a j2aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList3 = Z;
            if (i >= arrayList3.size()) {
                break;
            }
            e1a e1aVar = (e1a) arrayList3.get(i);
            if (e1aVar.U == j2aVar) {
                e1aVar.V = new d1a(e1aVar, j2aVar);
            }
            k2a k2aVar = e1aVar.O;
            if (k2aVar != null) {
                arrayList.add(k2aVar);
                arrayList2.add(e1aVar.V);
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
        a1a a1aVar = new a1a(new int[]{size}, runnable, objArr == true ? 1 : 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((k2a) arrayList.get(i2)).l((j2a) arrayList2.get(i2), a1aVar);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            k2a k2aVar2 = (k2a) arrayList4.get(i3);
            k2aVar2.getClass();
            if (!k2aVar2.b.post(new d2a(k2aVar2, a1aVar, (byte) 1))) {
                a1aVar.run();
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
        z0a z0aVar = new z0a(this, (byte) 0);
        this.Q = z0aVar;
        bm.h3(z0aVar, elapsedRealtime);
    }

    public final void L(j2a j2aVar) {
        if (this.U != j2aVar) {
            this.U = j2aVar;
            d1a d1aVar = j2aVar != null ? new d1a(this, j2aVar) : null;
            this.V = d1aVar;
            k2a k2aVar = this.O;
            if (k2aVar != null) {
                k2aVar.l(d1aVar, null);
            }
        }
    }

    @Override // eh6
    public final void a() {
        k2a k2aVar = this.O;
        if (k2aVar != null) {
            k2aVar.b.post(new gu(k2aVar, this.H, (byte) 5));
        }
    }

    @Override // eh6
    public final void d() {
        L(null);
    }

    @Override // eh6
    public final boolean q() {
        return true;
    }

    @Override // eh6
    public final void t() {
        z0a z0aVar = this.Q;
        if (z0aVar != null) {
            bm.r(z0aVar);
            this.Q = null;
        }
        byte b = 0;
        this.P = false;
        k2a k2aVar = this.O;
        if (k2aVar != null) {
            this.O = null;
            this.V = null;
            a0.add(k2aVar);
            b1a b1aVar = new b1a(k2aVar, b);
            if (!k2aVar.b.post(new d2a(k2aVar, b1aVar, (byte) 1))) {
                b1aVar.run();
            }
        }
        Z.remove(this);
    }

    @Override // eh6
    public final void v() {
        if (this.R == 0 || SystemClock.elapsedRealtime() - this.T < 60000) {
            return;
        }
        this.R = 0L;
        this.S = 0L;
    }

    @Override // eh6
    public final void w(TLRPC.TL_error tL_error) {
        bm.g3(new ay9(this, tL_error, (byte) 8));
    }

    @Override // eh6
    public final void x() {
        K();
    }

    @Override // eh6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        bm.g3(new z0a(this, (byte) 1));
    }

    @Override // eh6
    public final void z(boolean z) {
        k2a k2aVar = this.O;
        if (k2aVar != null) {
            k2aVar.k(z);
        }
    }
}
