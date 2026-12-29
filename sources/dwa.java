// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dwa implements aff {
    public final Context a;
    public final oef b;
    public final xn2 c;
    public final zef d;
    public final Executor e;
    public final boolean f;
    public qef g;
    public iqb h;
    public fv5 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public dwa(Context context, oef oefVar, xn2 xn2Var, zef zefVar, Executor executor, boolean z) {
        this.a = context;
        this.b = oefVar;
        this.c = xn2Var;
        this.d = zefVar;
        this.e = executor;
        yr4 yr4Var = fv5.b;
        this.i = gj9.e;
        this.f = z;
        this.l = -1;
    }

    @Override // aff
    public final void d() {
        qef qefVar = this.g;
        qefVar.getClass();
        xg3 xg3Var = (xg3) qefVar;
        yk9 yk9Var = xg3Var.v;
        if (yk9Var == null) {
            xwf.c("Replaying when enableReplayableCache is set to false");
        } else {
            if (yk9Var.j == 0) {
                return;
            }
            xg3Var.g.f(new qg3(xg3Var, (byte) 0), true);
        }
    }

    @Override // aff
    public final boolean f(int i) {
        this.g.getClass();
        return ((xg3) this.g).g();
    }

    @Override // aff
    public final void flush() {
        this.g.getClass();
        ((xg3) this.g).e();
    }

    @Override // aff
    public final int g(int i) {
        this.g.getClass();
        ws2 ws2Var = (ws2) ((xg3) this.g).f.j;
        if (ws2Var != null) {
            return ws2Var.g();
        }
        return 0;
    }

    @Override // aff
    public final void h(List list) {
        this.i = fv5.q(list);
    }

    @Override // aff
    public final void i(int i) {
        wyh.q(this.g == null && !this.j);
        wyh.p("This VideoGraph supports only one input.", this.l == -1);
        this.l = i;
        qef a = this.b.a(this.a, this.c, this.f, new ui2(this));
        this.g = a;
        iqb iqbVar = this.h;
        if (iqbVar != null) {
            ((xg3) a).j(iqbVar);
        }
    }

    @Override // aff
    public final Surface j(int i) {
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((xg3) this.g).f.h;
        String str = lbf.a;
        wyh.q(sparseArray.indexOfKey(1) >= 0);
        return ((dx5) sparseArray.get(1)).a.f();
    }

    @Override // aff
    public final void k(long j) {
        this.g.getClass();
        xg3 xg3Var = (xg3) this.g;
        wyh.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !xg3Var.j);
        xg3Var.g.g(new jg3(xg3Var, j, (byte) 1));
    }

    @Override // aff
    public final void l(int i, int i2, et4 et4Var, List list, long j) {
        this.g.getClass();
        qef qefVar = this.g;
        dv5 dv5Var = new dv5(4);
        dv5Var.d(list);
        dv5Var.d(this.i);
        ((xg3) qefVar).h(i2, j, et4Var, dv5Var.g());
    }

    @Override // aff
    public final void m(d8i d8iVar) {
        wyh.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", d8iVar.equals(d8i.e));
    }

    @Override // aff
    public final boolean n(int i, Bitmap bitmap, kv2 kv2Var) {
        this.g.getClass();
        return ((xg3) this.g).f(bitmap, kv2Var);
    }

    @Override // aff
    public final boolean o() {
        return this.k;
    }

    @Override // aff
    public final void p(iqb iqbVar) {
        this.h = iqbVar;
        qef qefVar = this.g;
        if (qefVar != null) {
            ((xg3) qefVar).j(iqbVar);
        }
    }

    @Override // aff
    public final void q(int i) {
        this.g.getClass();
        ((xg3) this.g).k();
    }

    @Override // aff
    public final void release() {
        if (this.j) {
            return;
        }
        qef qefVar = this.g;
        if (qefVar != null) {
            ((xg3) qefVar).i();
        }
        this.j = true;
    }

    @Override // aff
    public final void e() {
    }
}
