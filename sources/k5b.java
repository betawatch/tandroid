// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class k5b implements tke {
    public final Context a;
    public final hke b;
    public final lq2 c;
    public final ske d;
    public final Executor e;
    public final boolean f;
    public jke g;
    public yzb h;
    public t06 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public k5b(Context context, hke hkeVar, lq2 lq2Var, ske skeVar, Executor executor, boolean z) {
        this.a = context;
        this.b = hkeVar;
        this.c = lq2Var;
        this.d = skeVar;
        this.e = executor;
        vv4 vv4Var = t06.b;
        this.i = tq9.e;
        this.f = z;
        this.l = -1;
    }

    @Override // tke
    public final void d() {
        jke jkeVar = this.g;
        jkeVar.getClass();
        rj3 rj3Var = (rj3) jkeVar;
        ks9 ks9Var = rj3Var.v;
        if (ks9Var == null) {
            y5f.c("Replaying when enableReplayableCache is set to false");
        } else {
            if (ks9Var.j == 0) {
                return;
            }
            rj3Var.g.f(new kj3(rj3Var, (byte) 0), true);
        }
    }

    @Override // tke
    public final boolean f(int i) {
        this.g.getClass();
        return ((rj3) this.g).g();
    }

    @Override // tke
    public final void flush() {
        this.g.getClass();
        ((rj3) this.g).e();
    }

    @Override // tke
    public final int g(int i) {
        this.g.getClass();
        kv2 kv2Var = (kv2) ((rj3) this.g).f.j;
        if (kv2Var != null) {
            return kv2Var.g();
        }
        return 0;
    }

    @Override // tke
    public final void h(List list) {
        this.i = t06.q(list);
    }

    @Override // tke
    public final void i(int i) {
        i4h.q(this.g == null && !this.j);
        i4h.p("This VideoGraph supports only one input.", this.l == -1);
        this.l = i;
        jke a = this.b.a(this.a, this.c, this.f, new gl2(this));
        this.g = a;
        yzb yzbVar = this.h;
        if (yzbVar != null) {
            ((rj3) a).j(yzbVar);
        }
    }

    @Override // tke
    public final Surface j(int i) {
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((rj3) this.g).f.h;
        String str = ghe.a;
        i4h.q(sparseArray.indexOfKey(1) >= 0);
        return ((r26) sparseArray.get(1)).a.f();
    }

    @Override // tke
    public final void k(long j) {
        this.g.getClass();
        rj3 rj3Var = (rj3) this.g;
        i4h.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !rj3Var.j);
        rj3Var.g.g(new dj3(rj3Var, j, (byte) 1));
    }

    @Override // tke
    public final void l(int i, int i2, cx4 cx4Var, List list, long j) {
        this.g.getClass();
        jke jkeVar = this.g;
        r06 r06Var = new r06(4);
        r06Var.d(list);
        r06Var.d(this.i);
        ((rj3) jkeVar).h(i2, j, cx4Var, r06Var.g());
    }

    @Override // tke
    public final void m(ceh cehVar) {
        i4h.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", cehVar.equals(ceh.e));
    }

    @Override // tke
    public final boolean n(int i, Bitmap bitmap, by2 by2Var) {
        this.g.getClass();
        return ((rj3) this.g).f(bitmap, by2Var);
    }

    @Override // tke
    public final boolean o() {
        return this.k;
    }

    @Override // tke
    public final void p(yzb yzbVar) {
        this.h = yzbVar;
        jke jkeVar = this.g;
        if (jkeVar != null) {
            ((rj3) jkeVar).j(yzbVar);
        }
    }

    @Override // tke
    public final void q(int i) {
        this.g.getClass();
        ((rj3) this.g).k();
    }

    @Override // tke
    public final void release() {
        if (this.j) {
            return;
        }
        jke jkeVar = this.g;
        if (jkeVar != null) {
            ((rj3) jkeVar).i();
        }
        this.j = true;
    }

    @Override // tke
    public final void e() {
    }
}
