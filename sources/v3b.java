// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v3b implements dzc {
    public final Context a;
    public final ryc b;
    public final rp2 c;
    public final czc d;
    public final Executor e;
    public final boolean f;
    public tyc g;
    public dyb h;
    public uz5 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public v3b(Context context, ryc rycVar, rp2 rp2Var, czc czcVar, Executor executor, boolean z) {
        this.a = context;
        this.b = rycVar;
        this.c = rp2Var;
        this.d = czcVar;
        this.e = executor;
        xu4 xu4Var = uz5.b;
        this.i = hp9.e;
        this.f = z;
        this.l = -1;
    }

    @Override // dzc
    public final void d() {
        tyc tycVar = this.g;
        tycVar.getClass();
        wi3 wi3Var = (wi3) tycVar;
        yq9 yq9Var = wi3Var.v;
        if (yq9Var == null) {
            nhc.i("Replaying when enableReplayableCache is set to false");
        } else {
            if (yq9Var.j == 0) {
                return;
            }
            wi3Var.g.f(new oi3(wi3Var, (byte) 0), true);
        }
    }

    @Override // dzc
    public final boolean f(int i) {
        this.g.getClass();
        return ((wi3) this.g).g();
    }

    @Override // dzc
    public final void flush() {
        this.g.getClass();
        ((wi3) this.g).e();
    }

    @Override // dzc
    public final int g(int i) {
        this.g.getClass();
        pu2 pu2Var = (pu2) ((wi3) this.g).f.j;
        if (pu2Var != null) {
            return pu2Var.g();
        }
        return 0;
    }

    @Override // dzc
    public final void h(List list) {
        this.i = uz5.q(list);
    }

    @Override // dzc
    public final void i(int i) {
        nif.q(this.g == null && !this.j);
        nif.p("This VideoGraph supports only one input.", this.l == -1);
        this.l = i;
        tyc a = this.b.a(this.a, this.c, this.f, new mk2(this));
        this.g = a;
        dyb dybVar = this.h;
        if (dybVar != null) {
            ((wi3) a).j(dybVar);
        }
    }

    @Override // dzc
    public final Surface j(int i) {
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((wi3) this.g).f.h;
        String str = ovc.a;
        nif.q(sparseArray.indexOfKey(1) >= 0);
        return ((s16) sparseArray.get(1)).a.f();
    }

    @Override // dzc
    public final void k(long j) {
        this.g.getClass();
        wi3 wi3Var = (wi3) this.g;
        nif.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !wi3Var.j);
        wi3Var.g.g(new hi3(wi3Var, j, (byte) 1));
    }

    @Override // dzc
    public final void l(int i, int i2, ew4 ew4Var, List list, long j) {
        this.g.getClass();
        tyc tycVar = this.g;
        sz5 sz5Var = new sz5(4);
        sz5Var.d(list);
        sz5Var.d(this.i);
        ((wi3) tycVar).h(i2, j, ew4Var, sz5Var.g());
    }

    @Override // dzc
    public final void m(jsf jsfVar) {
        nif.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", jsfVar.equals(jsf.e));
    }

    @Override // dzc
    public final boolean n(int i, Bitmap bitmap, gx2 gx2Var) {
        this.g.getClass();
        return ((wi3) this.g).f(bitmap, gx2Var);
    }

    @Override // dzc
    public final boolean o() {
        return this.k;
    }

    @Override // dzc
    public final void p(dyb dybVar) {
        this.h = dybVar;
        tyc tycVar = this.g;
        if (tycVar != null) {
            ((wi3) tycVar).j(dybVar);
        }
    }

    @Override // dzc
    public final void q(int i) {
        this.g.getClass();
        ((wi3) this.g).k();
    }

    @Override // dzc
    public final void release() {
        if (this.j) {
            return;
        }
        tyc tycVar = this.g;
        if (tycVar != null) {
            ((wi3) tycVar).i();
        }
        this.j = true;
    }

    @Override // dzc
    public final void e() {
    }
}
