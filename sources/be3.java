// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class be3 implements ekc {
    public final tic a;
    public final uic b;
    public final zic c;
    public final ArrayDeque d;
    public final al4 e;
    public Surface f;
    public np4 g;
    public long h;
    public ckc i;
    public Executor j;
    public ric k;

    public be3(tic ticVar, uic uicVar, skb skbVar) {
        this.a = ticVar;
        this.b = uicVar;
        ticVar.k = skbVar;
        al4 al4Var = new al4(new hu2(ticVar, (byte) 20));
        this.e = al4Var;
        this.c = new zic(new vz6(this), ticVar, uicVar, al4Var);
        this.d = new ArrayDeque();
        this.g = new np4(new mp4());
        this.h = -9223372036854775807L;
        this.i = ckc.C;
        this.j = new ic((byte) 2);
        this.k = new zd3();
    }

    @Override // ekc
    public final boolean a() {
        zic zicVar = this.c;
        long j = zicVar.k;
        return j != -9223372036854775807L && zicVar.j == j;
    }

    @Override // ekc
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // ekc
    public final void c(Surface surface, kqa kqaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // ekc
    public final void d(float f) {
        this.a.g(f);
    }

    @Override // ekc
    public final void e() {
        this.b.b();
        tic ticVar = this.a;
        ticVar.d = false;
        ticVar.h = -9223372036854775807L;
        yic yicVar = ticVar.b;
        yicVar.d = false;
        vic vicVar = yicVar.c;
        if (vicVar != null) {
            vicVar.b();
        }
        yicVar.a();
    }

    @Override // ekc
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override // ekc
    public final void g(zh4 zh4Var) {
        this.i = zh4Var;
        this.j = zo3.a;
    }

    @Override // ekc
    public final void h(np4 np4Var, long j, int i, List list) {
        u0f.p(list.isEmpty());
        int i2 = np4Var.A;
        int i3 = np4Var.B;
        np4 np4Var2 = this.g;
        int i4 = np4Var2.A;
        zic zicVar = this.c;
        if (i2 != i4 || i3 != np4Var2.B) {
            iq iqVar = zicVar.d;
            long j2 = zicVar.i;
            iqVar.a(j2 == -9223372036854775807L ? 0L : j2 + 1, new fkc(i2, i3));
        }
        float f = np4Var.F;
        if (f != this.g.F) {
            al4 al4Var = this.e;
            al4Var.f = f;
            al4Var.a.c();
            al4Var.b.c();
            al4Var.c = false;
            al4Var.d = -9223372036854775807L;
            al4Var.e = 0;
            al4Var.c();
        }
        this.g = np4Var;
        if (j != this.h) {
            if (zicVar.f.c == 0) {
                zicVar.b.e(i);
                zicVar.m = j;
            } else {
                iq iqVar2 = zicVar.e;
                long j3 = zicVar.i;
                iqVar2.a(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // ekc
    public final void i(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // ekc
    public final void j() {
        zic zicVar = this.c;
        long j = zicVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            zicVar.i = Long.MIN_VALUE;
            zicVar.j = Long.MIN_VALUE;
        }
        zicVar.k = j;
    }

    @Override // ekc
    public final void k(int i) {
        yic yicVar = this.a.b;
        if (yicVar.i == i) {
            return;
        }
        yicVar.i = i;
        yicVar.c(true);
    }

    @Override // ekc
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // ekc
    public final boolean m(long j, gp6 gp6Var) {
        this.d.add(gp6Var);
        zic zicVar = this.c;
        mu4 mu4Var = zicVar.f;
        int i = mu4Var.c;
        long[] jArr = (long[]) mu4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                llb.c();
                return false;
            }
            ?? r5 = new long[length];
            int length2 = jArr.length;
            int i2 = mu4Var.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) mu4Var.e, 0, r5, i3, i2);
            mu4Var.a = 0;
            int i4 = mu4Var.c;
            mu4Var.b = i4 - 1;
            mu4Var.e = r5;
            mu4Var.d = length - 1;
            i = i4;
            jArr = r5;
        }
        int i5 = (mu4Var.b + 1) & mu4Var.d;
        mu4Var.b = i5;
        jArr[i5] = j;
        mu4Var.c = i + 1;
        zicVar.i = j;
        zicVar.k = -9223372036854775807L;
        this.j.execute(new fe2(this, (byte) 29));
        return true;
    }

    @Override // ekc
    public final boolean n(np4 np4Var) {
        return true;
    }

    @Override // ekc
    public final void o(boolean z) {
        if (z) {
            tic ticVar = this.a;
            ticVar.b.b();
            ticVar.f = -9223372036854775807L;
            ticVar.e = Math.min(ticVar.e, 1);
            ticVar.h = -9223372036854775807L;
            ticVar.m = false;
        }
        this.b.b();
        zic zicVar = this.c;
        iq iqVar = zicVar.d;
        mu4 mu4Var = zicVar.f;
        mu4Var.a = 0;
        mu4Var.b = -1;
        mu4Var.c = 0;
        zicVar.i = -9223372036854775807L;
        zicVar.j = -9223372036854775807L;
        zicVar.k = -9223372036854775807L;
        iq iqVar2 = zicVar.e;
        if (iqVar2.p() > 0) {
            u0f.f(iqVar2.p() > 0);
            while (iqVar2.p() > 1) {
                iqVar2.i();
            }
            Object i = iqVar2.i();
            i.getClass();
            zicVar.m = ((Long) i).longValue();
        }
        if (iqVar.p() > 0) {
            u0f.f(iqVar.p() > 0);
            while (iqVar.p() > 1) {
                iqVar.i();
            }
            Object i2 = iqVar.i();
            i2.getClass();
            iqVar.a(0L, (fkc) i2);
        }
        this.d.clear();
    }

    @Override // ekc
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // ekc
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (p64 e) {
            throw new dkc(e, this.g);
        }
    }

    @Override // ekc
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override // ekc
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override // ekc
    public final void t(ric ricVar) {
        this.k = ricVar;
    }

    @Override // ekc
    public final void u() {
        throw new UnsupportedOperationException();
    }

    @Override // ekc
    public final boolean v() {
        return true;
    }

    @Override // ekc
    public final void w() {
        tic ticVar = this.a;
        if (ticVar.e == 0) {
            ticVar.e = 1;
        }
    }

    @Override // ekc
    public final void release() {
    }
}
