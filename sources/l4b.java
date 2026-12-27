// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l4b implements eje {
    public final Context a;
    public final sie b;
    public final kq2 c;
    public final dje d;
    public final Executor e;
    public final boolean f;
    public uie g;
    public ryb h;
    public r06 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public l4b(Context context, sie sieVar, kq2 kq2Var, dje djeVar, Executor executor, boolean z) {
        this.a = context;
        this.b = sieVar;
        this.c = kq2Var;
        this.d = djeVar;
        this.e = executor;
        uv4 uv4Var = r06.b;
        this.i = up9.e;
        this.f = z;
        this.l = -1;
    }

    @Override // eje
    public final void d() {
        uie uieVar = this.g;
        uieVar.getClass();
        qj3 qj3Var = (qj3) uieVar;
        lr9 lr9Var = qj3Var.v;
        if (lr9Var == null) {
            j4f.c("Replaying when enableReplayableCache is set to false");
        } else {
            if (lr9Var.j == 0) {
                return;
            }
            qj3Var.g.f(new jj3(qj3Var, (byte) 0), true);
        }
    }

    @Override // eje
    public final boolean f(int i) {
        this.g.getClass();
        return ((qj3) this.g).g();
    }

    @Override // eje
    public final void flush() {
        this.g.getClass();
        ((qj3) this.g).e();
    }

    @Override // eje
    public final int g(int i) {
        this.g.getClass();
        jv2 jv2Var = (jv2) ((qj3) this.g).f.j;
        if (jv2Var != null) {
            return jv2Var.g();
        }
        return 0;
    }

    @Override // eje
    public final void h(List list) {
        this.i = r06.q(list);
    }

    @Override // eje
    public final void i(int i) {
        v2h.q(this.g == null && !this.j);
        v2h.p("This VideoGraph supports only one input.", this.l == -1);
        this.l = i;
        uie a = this.b.a(this.a, this.c, this.f, new fl2(this));
        this.g = a;
        ryb rybVar = this.h;
        if (rybVar != null) {
            ((qj3) a).j(rybVar);
        }
    }

    @Override // eje
    public final Surface j(int i) {
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((qj3) this.g).f.h;
        String str = ufe.a;
        v2h.q(sparseArray.indexOfKey(1) >= 0);
        return ((p26) sparseArray.get(1)).a.f();
    }

    @Override // eje
    public final void k(long j) {
        this.g.getClass();
        qj3 qj3Var = (qj3) this.g;
        v2h.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !qj3Var.j);
        qj3Var.g.g(new cj3(qj3Var, j, (byte) 1));
    }

    @Override // eje
    public final void l(int i, int i2, bx4 bx4Var, List list, long j) {
        this.g.getClass();
        uie uieVar = this.g;
        p06 p06Var = new p06(4);
        p06Var.d(list);
        p06Var.d(this.i);
        ((qj3) uieVar).h(i2, j, bx4Var, p06Var.g());
    }

    @Override // eje
    public final void m(nch nchVar) {
        v2h.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", nchVar.equals(nch.e));
    }

    @Override // eje
    public final boolean n(int i, Bitmap bitmap, ay2 ay2Var) {
        this.g.getClass();
        return ((qj3) this.g).f(bitmap, ay2Var);
    }

    @Override // eje
    public final boolean o() {
        return this.k;
    }

    @Override // eje
    public final void p(ryb rybVar) {
        this.h = rybVar;
        uie uieVar = this.g;
        if (uieVar != null) {
            ((qj3) uieVar).j(rybVar);
        }
    }

    @Override // eje
    public final void q(int i) {
        this.g.getClass();
        ((qj3) this.g).k();
    }

    @Override // eje
    public final void release() {
        if (this.j) {
            return;
        }
        uie uieVar = this.g;
        if (uieVar != null) {
            ((qj3) uieVar).i();
        }
        this.j = true;
    }

    @Override // eje
    public final void e() {
    }
}
