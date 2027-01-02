// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pka implements dnf {
    public final Context a;
    public final rmf b;
    public final nl2 c;
    public final cnf d;
    public final Executor e;
    public final boolean f;
    public tmf g;
    public pdb h;
    public xp5 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public pka(Context context, rmf rmfVar, nl2 nl2Var, cnf cnfVar, Executor executor, boolean z) {
        this.a = context;
        this.b = rmfVar;
        this.c = nl2Var;
        this.d = cnfVar;
        this.e = executor;
        sn4 sn4Var = xp5.b;
        this.i = da9.e;
        this.f = z;
        this.l = -1;
    }

    @Override // dnf
    public final void e() {
        tmf tmfVar = this.g;
        tmfVar.getClass();
        ce3 ce3Var = (ce3) tmfVar;
        ub9 ub9Var = ce3Var.v;
        if (ub9Var == null) {
            o4g.c("Replaying when enableReplayableCache is set to false");
        } else {
            if (ub9Var.j == 0) {
                return;
            }
            ce3Var.g.f(new vd3(ce3Var, (byte) 0), true);
        }
    }

    @Override // dnf
    public final void flush() {
        this.g.getClass();
        ((ce3) this.g).e();
    }

    @Override // dnf
    public final boolean g(int i) {
        this.g.getClass();
        return ((ce3) this.g).g();
    }

    @Override // dnf
    public final int h(int i) {
        this.g.getClass();
        kq2 kq2Var = (kq2) ((ce3) this.g).f.j;
        if (kq2Var != null) {
            return kq2Var.g();
        }
        return 0;
    }

    @Override // dnf
    public final void i(List list) {
        this.i = xp5.q(list);
    }

    @Override // dnf
    public final void j(int i) {
        d7i.q(this.g == null && !this.j);
        d7i.p("This VideoGraph supports only one input.", this.l == -1);
        this.l = i;
        tmf a = this.b.a(this.a, this.c, this.f, new mg2(this));
        this.g = a;
        pdb pdbVar = this.h;
        if (pdbVar != null) {
            ((ce3) a).j(pdbVar);
        }
    }

    @Override // dnf
    public final Surface k(int i) {
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((ce3) this.g).f.h;
        String str = ojf.a;
        d7i.q(sparseArray.indexOfKey(1) >= 0);
        return ((vr5) sparseArray.get(1)).a.f();
    }

    @Override // dnf
    public final void l(long j) {
        this.g.getClass();
        ce3 ce3Var = (ce3) this.g;
        d7i.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !ce3Var.j);
        ce3Var.g.g(new od3(ce3Var, j, (byte) 1));
    }

    @Override // dnf
    public final void m(int i, int i2, wo4 wo4Var, List list, long j) {
        this.g.getClass();
        tmf tmfVar = this.g;
        vp5 vp5Var = new vp5(4);
        vp5Var.d(list);
        vp5Var.d(this.i);
        ((ce3) tmfVar).h(i2, j, wo4Var, vp5Var.g());
    }

    @Override // dnf
    public final void n(kfi kfiVar) {
        d7i.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", kfiVar.equals(kfi.d));
    }

    @Override // dnf
    public final boolean o(int i, Bitmap bitmap, ys2 ys2Var) {
        this.g.getClass();
        return ((ce3) this.g).f(bitmap, ys2Var);
    }

    @Override // dnf
    public final boolean p() {
        return this.k;
    }

    @Override // dnf
    public final void q(pdb pdbVar) {
        this.h = pdbVar;
        tmf tmfVar = this.g;
        if (tmfVar != null) {
            ((ce3) tmfVar).j(pdbVar);
        }
    }

    @Override // dnf
    public final void r(int i) {
        this.g.getClass();
        ((ce3) this.g).k();
    }

    @Override // dnf
    public final void release() {
        if (this.j) {
            return;
        }
        tmf tmfVar = this.g;
        if (tmfVar != null) {
            ((ce3) tmfVar).i();
        }
        this.j = true;
    }

    @Override // dnf
    public final void f() {
    }
}
