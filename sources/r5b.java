// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r5b implements o1d {
    public final Context a;
    public final c1d b;
    public final tq2 c;
    public final n1d d;
    public final Executor e;
    public final boolean f;
    public e1d g;
    public f0c h;
    public b16 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public r5b(Context context, c1d c1dVar, tq2 tq2Var, n1d n1dVar, Executor executor, boolean z) {
        this.a = context;
        this.b = c1dVar;
        this.c = tq2Var;
        this.d = n1dVar;
        this.e = executor;
        bw4 bw4Var = b16.b;
        this.i = zq9.e;
        this.f = z;
        this.l = -1;
    }

    @Override // o1d
    public final void d() {
        e1d e1dVar = this.g;
        e1dVar.getClass();
        ak3 ak3Var = (ak3) e1dVar;
        qs9 qs9Var = ak3Var.v;
        if (qs9Var == null) {
            yid.d("Replaying when enableReplayableCache is set to false");
        } else {
            if (qs9Var.j == 0) {
                return;
            }
            ak3Var.g.f(new tj3(ak3Var, (byte) 0), true);
        }
    }

    @Override // o1d
    public final boolean f(int i) {
        this.g.getClass();
        return ((ak3) this.g).g();
    }

    @Override // o1d
    public final void flush() {
        this.g.getClass();
        ((ak3) this.g).e();
    }

    @Override // o1d
    public final int g(int i) {
        this.g.getClass();
        sv2 sv2Var = (sv2) ((ak3) this.g).f.j;
        if (sv2Var != null) {
            return sv2Var.g();
        }
        return 0;
    }

    @Override // o1d
    public final void h(List list) {
        this.i = b16.q(list);
    }

    @Override // o1d
    public final void i(int i) {
        alf.q(this.g == null && !this.j);
        alf.p("This VideoGraph supports only one input.", this.l == -1);
        this.l = i;
        e1d a = this.b.a(this.a, this.c, this.f, new pl2(this));
        this.g = a;
        f0c f0cVar = this.h;
        if (f0cVar != null) {
            ((ak3) a).j(f0cVar);
        }
    }

    @Override // o1d
    public final Surface j(int i) {
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((ak3) this.g).f.h;
        String str = ayc.a;
        alf.q(sparseArray.indexOfKey(1) >= 0);
        return ((z26) sparseArray.get(1)).a.f();
    }

    @Override // o1d
    public final void k(long j) {
        this.g.getClass();
        ak3 ak3Var = (ak3) this.g;
        alf.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !ak3Var.j);
        ak3Var.g.g(new mj3(ak3Var, j, (byte) 1));
    }

    @Override // o1d
    public final void l(int i, int i2, ix4 ix4Var, List list, long j) {
        this.g.getClass();
        e1d e1dVar = this.g;
        z06 z06Var = new z06(4);
        z06Var.d(list);
        z06Var.d(this.i);
        ((ak3) e1dVar).h(i2, j, ix4Var, z06Var.g());
    }

    @Override // o1d
    public final void m(wuf wufVar) {
        alf.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", wufVar.equals(wuf.e));
    }

    @Override // o1d
    public final boolean n(int i, Bitmap bitmap, jy2 jy2Var) {
        this.g.getClass();
        return ((ak3) this.g).f(bitmap, jy2Var);
    }

    @Override // o1d
    public final boolean o() {
        return this.k;
    }

    @Override // o1d
    public final void p(f0c f0cVar) {
        this.h = f0cVar;
        e1d e1dVar = this.g;
        if (e1dVar != null) {
            ((ak3) e1dVar).j(f0cVar);
        }
    }

    @Override // o1d
    public final void q(int i) {
        this.g.getClass();
        ((ak3) this.g).k();
    }

    @Override // o1d
    public final void release() {
        if (this.j) {
            return;
        }
        e1d e1dVar = this.g;
        if (e1dVar != null) {
            ((ak3) e1dVar).i();
        }
        this.j = true;
    }

    @Override // o1d
    public final void e() {
    }
}
