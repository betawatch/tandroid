// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ig3 implements auc {
    public final msc a;
    public final nsc b;
    public final ssc c;
    public final ArrayDeque d;
    public final un4 e;
    public Surface f;
    public is4 g;
    public long h;
    public ytc i;
    public Executor j;
    public ksc k;

    public ig3(msc mscVar, nsc nscVar, itb itbVar) {
        this.a = mscVar;
        this.b = nscVar;
        mscVar.k = itbVar;
        un4 un4Var = new un4(new uv2(mscVar, (byte) 21));
        this.e = un4Var;
        this.c = new ssc(new a57((Object) this, (byte) 20), mscVar, nscVar, un4Var);
        this.d = new ArrayDeque();
        this.g = new is4(new hs4());
        this.h = -9223372036854775807L;
        this.i = ytc.C;
        this.j = new tc((byte) 2);
        this.k = new gg3();
    }

    @Override // auc
    public final boolean a() {
        ssc sscVar = this.c;
        long j = sscVar.k;
        return j != -9223372036854775807L && sscVar.j == j;
    }

    @Override // auc
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // auc
    public final void c(Surface surface, kya kyaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // auc
    public final void d() {
        this.b.b();
        msc mscVar = this.a;
        mscVar.d = false;
        mscVar.h = -9223372036854775807L;
        rsc rscVar = mscVar.b;
        rscVar.d = false;
        osc oscVar = rscVar.c;
        if (oscVar != null) {
            oscVar.b();
        }
        rscVar.a();
    }

    @Override // auc
    public final void e(float f) {
        this.a.g(f);
    }

    @Override // auc
    public final void f(en4 en4Var) {
        this.i = en4Var;
        this.j = pr3.a;
    }

    @Override // auc
    public final void g() {
        this.b.b();
        this.a.d();
    }

    @Override // auc
    public final void h(is4 is4Var, long j, int i, List list) {
        vaf.p(list.isEmpty());
        int i2 = is4Var.A;
        int i3 = is4Var.B;
        is4 is4Var2 = this.g;
        int i4 = is4Var2.A;
        ssc sscVar = this.c;
        if (i2 != i4 || i3 != is4Var2.B) {
            ir irVar = sscVar.d;
            long j2 = sscVar.i;
            irVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new buc(i2, i3));
        }
        float f = is4Var.F;
        if (f != this.g.F) {
            un4 un4Var = this.e;
            un4Var.f = f;
            un4Var.a.c();
            un4Var.b.c();
            un4Var.c = false;
            un4Var.d = -9223372036854775807L;
            un4Var.e = 0;
            un4Var.c();
        }
        this.g = is4Var;
        if (j != this.h) {
            if (sscVar.f.c == 0) {
                sscVar.b.e(i);
                sscVar.m = j;
            } else {
                ir irVar2 = sscVar.e;
                long j3 = sscVar.i;
                irVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // auc
    public final void i(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // auc
    public final void j() {
        ssc sscVar = this.c;
        long j = sscVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            sscVar.i = Long.MIN_VALUE;
            sscVar.j = Long.MIN_VALUE;
        }
        sscVar.k = j;
    }

    @Override // auc
    public final void k(int i) {
        rsc rscVar = this.a.b;
        if (rscVar.i == i) {
            return;
        }
        rscVar.i = i;
        rscVar.c(true);
    }

    @Override // auc
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // auc
    public final boolean m(long j, uu6 uu6Var) {
        this.d.add(uu6Var);
        ssc sscVar = this.c;
        qx4 qx4Var = sscVar.f;
        int i = qx4Var.c;
        long[] jArr = (long[]) qx4Var.e;
        byte b = 1;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                cub.a();
                return false;
            }
            ?? r5 = new long[length];
            int length2 = jArr.length;
            int i2 = qx4Var.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) qx4Var.e, 0, r5, i3, i2);
            qx4Var.a = 0;
            int i4 = qx4Var.c;
            qx4Var.b = i4 - 1;
            qx4Var.e = r5;
            qx4Var.d = length - 1;
            i = i4;
            jArr = r5;
        }
        int i5 = (qx4Var.b + 1) & qx4Var.d;
        qx4Var.b = i5;
        jArr[i5] = j;
        qx4Var.c = i + 1;
        sscVar.i = j;
        sscVar.k = -9223372036854775807L;
        this.j.execute(new uf3(this, b));
        return true;
    }

    @Override // auc
    public final boolean n(is4 is4Var) {
        return true;
    }

    @Override // auc
    public final void o(boolean z) {
        if (z) {
            msc mscVar = this.a;
            mscVar.b.b();
            mscVar.f = -9223372036854775807L;
            mscVar.e = Math.min(mscVar.e, 1);
            mscVar.h = -9223372036854775807L;
            mscVar.m = false;
        }
        this.b.b();
        ssc sscVar = this.c;
        ir irVar = sscVar.d;
        qx4 qx4Var = sscVar.f;
        qx4Var.a = 0;
        qx4Var.b = -1;
        qx4Var.c = 0;
        sscVar.i = -9223372036854775807L;
        sscVar.j = -9223372036854775807L;
        sscVar.k = -9223372036854775807L;
        ir irVar2 = sscVar.e;
        if (irVar2.s() > 0) {
            vaf.f(irVar2.s() > 0);
            while (irVar2.s() > 1) {
                irVar2.l();
            }
            Object l = irVar2.l();
            l.getClass();
            sscVar.m = ((Long) l).longValue();
        }
        if (irVar.s() > 0) {
            vaf.f(irVar.s() > 0);
            while (irVar.s() > 1) {
                irVar.l();
            }
            Object l2 = irVar.l();
            l2.getClass();
            irVar.b(0L, (buc) l2);
        }
        this.d.clear();
    }

    @Override // auc
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // auc
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (a94 e) {
            throw new ztc(e, this.g);
        }
    }

    @Override // auc
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override // auc
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override // auc
    public final void t(ksc kscVar) {
        this.k = kscVar;
    }

    @Override // auc
    public final void u() {
        throw new UnsupportedOperationException();
    }

    @Override // auc
    public final boolean v() {
        return true;
    }

    @Override // auc
    public final void w() {
        msc mscVar = this.a;
        if (mscVar.e == 0) {
            mscVar.e = 1;
        }
    }

    @Override // auc
    public final void release() {
    }
}
