// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mpa implements dnf {
    public final Context a;
    public final rmf b;
    public final jm2 c;
    public final cnf d;
    public final Executor e;
    public final boolean f;
    public tmf g;
    public xib h;
    public vr5 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public mpa(Context context, rmf rmfVar, jm2 jm2Var, cnf cnfVar, Executor executor, boolean z) {
        this.a = context;
        this.b = rmfVar;
        this.c = jm2Var;
        this.d = cnfVar;
        this.e = executor;
        mp4 mp4Var = vr5.b;
        this.i = wd9.e;
        this.f = z;
        this.l = -1;
    }

    @Override // dnf
    public final void e() {
        tmf tmfVar = this.g;
        tmfVar.getClass();
        gf3 gf3Var = (gf3) tmfVar;
        nf9 nf9Var = gf3Var.v;
        if (nf9Var == null) {
            w7g.c("Replaying when enableReplayableCache is set to false");
        } else {
            if (nf9Var.j == 0) {
                return;
            }
            gf3Var.g.f(new ze3(gf3Var, (byte) 0), true);
        }
    }

    @Override // dnf
    public final void flush() {
        this.g.getClass();
        ((gf3) this.g).e();
    }

    @Override // dnf
    public final boolean g(int i) {
        this.g.getClass();
        return ((gf3) this.g).g();
    }

    @Override // dnf
    public final int h(int i) {
        this.g.getClass();
        gr2 gr2Var = (gr2) ((gf3) this.g).f.j;
        if (gr2Var != null) {
            return gr2Var.g();
        }
        return 0;
    }

    @Override // dnf
    public final void i(List list) {
        this.i = vr5.q(list);
    }

    @Override // dnf
    public final void j(int i) {
        a7i.q(this.g == null && !this.j);
        a7i.p("This VideoGraph supports only one input.", this.l == -1);
        this.l = i;
        tmf a = this.b.a(this.a, this.c, this.f, new hh2(this));
        this.g = a;
        xib xibVar = this.h;
        if (xibVar != null) {
            ((gf3) a).j(xibVar);
        }
    }

    @Override // dnf
    public final Surface k(int i) {
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((gf3) this.g).f.h;
        String str = pjf.a;
        a7i.q(sparseArray.indexOfKey(1) >= 0);
        return ((tt5) sparseArray.get(1)).a.f();
    }

    @Override // dnf
    public final void l(long j) {
        this.g.getClass();
        gf3 gf3Var = (gf3) this.g;
        a7i.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !gf3Var.j);
        gf3Var.g.g(new se3(gf3Var, j, (byte) 1));
    }

    @Override // dnf
    public final void m(int i, int i2, qq4 qq4Var, List list, long j) {
        this.g.getClass();
        tmf tmfVar = this.g;
        tr5 tr5Var = new tr5(4);
        tr5Var.d(list);
        tr5Var.d(this.i);
        ((gf3) tmfVar).h(i2, j, qq4Var, tr5Var.g());
    }

    @Override // dnf
    public final void n(rfi rfiVar) {
        a7i.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", rfiVar.equals(rfi.d));
    }

    @Override // dnf
    public final boolean o(int i, Bitmap bitmap, vt2 vt2Var) {
        this.g.getClass();
        return ((gf3) this.g).f(bitmap, vt2Var);
    }

    @Override // dnf
    public final boolean p() {
        return this.k;
    }

    @Override // dnf
    public final void q(xib xibVar) {
        this.h = xibVar;
        tmf tmfVar = this.g;
        if (tmfVar != null) {
            ((gf3) tmfVar).j(xibVar);
        }
    }

    @Override // dnf
    public final void r(int i) {
        this.g.getClass();
        ((gf3) this.g).k();
    }

    @Override // dnf
    public final void release() {
        if (this.j) {
            return;
        }
        tmf tmfVar = this.g;
        if (tmfVar != null) {
            ((gf3) tmfVar).i();
        }
        this.j = true;
    }

    @Override // dnf
    public final void f() {
    }
}
