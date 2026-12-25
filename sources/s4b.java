// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s4b implements c0d {
    public final Context a;
    public final qzc b;
    public final rq2 c;
    public final b0d d;
    public final Executor e;
    public final boolean f;
    public szc g;
    public yyb h;
    public x06 i;
    public boolean j;
    public volatile boolean k;
    public int l;

    public s4b(Context context, qzc qzcVar, rq2 rq2Var, b0d b0dVar, Executor executor, boolean z) {
        this.a = context;
        this.b = qzcVar;
        this.c = rq2Var;
        this.d = b0dVar;
        this.e = executor;
        zv4 zv4Var = x06.b;
        this.i = zp9.e;
        this.f = z;
        this.l = -1;
    }

    @Override // c0d
    public final void d() {
        szc szcVar = this.g;
        szcVar.getClass();
        yj3 yj3Var = (yj3) szcVar;
        qr9 qr9Var = yj3Var.v;
        if (qr9Var == null) {
            bid.c("Replaying when enableReplayableCache is set to false");
        } else {
            if (qr9Var.j == 0) {
                return;
            }
            yj3Var.g.f(new rj3(yj3Var, (byte) 0), true);
        }
    }

    @Override // c0d
    public final boolean f(int i) {
        this.g.getClass();
        return ((yj3) this.g).g();
    }

    @Override // c0d
    public final void flush() {
        this.g.getClass();
        ((yj3) this.g).e();
    }

    @Override // c0d
    public final int g(int i) {
        this.g.getClass();
        qv2 qv2Var = (qv2) ((yj3) this.g).f.j;
        if (qv2Var != null) {
            return qv2Var.g();
        }
        return 0;
    }

    @Override // c0d
    public final void h(List list) {
        this.i = x06.q(list);
    }

    @Override // c0d
    public final void i(int i) {
        tjf.q(this.g == null && !this.j);
        tjf.p("This VideoGraph supports only one input.", this.l == -1);
        this.l = i;
        szc a = this.b.a(this.a, this.c, this.f, new nl2(this));
        this.g = a;
        yyb yybVar = this.h;
        if (yybVar != null) {
            ((yj3) a).j(yybVar);
        }
    }

    @Override // c0d
    public final Surface j(int i) {
        this.g.getClass();
        SparseArray sparseArray = (SparseArray) ((yj3) this.g).f.h;
        String str = swc.a;
        tjf.q(sparseArray.indexOfKey(1) >= 0);
        return ((v26) sparseArray.get(1)).a.f();
    }

    @Override // c0d
    public final void k(long j) {
        this.g.getClass();
        yj3 yj3Var = (yj3) this.g;
        tjf.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !yj3Var.j);
        yj3Var.g.g(new kj3(yj3Var, j, (byte) 1));
    }

    @Override // c0d
    public final void l(int i, int i2, gx4 gx4Var, List list, long j) {
        this.g.getClass();
        szc szcVar = this.g;
        v06 v06Var = new v06(4);
        v06Var.d(list);
        v06Var.d(this.i);
        ((yj3) szcVar).h(i2, j, gx4Var, v06Var.g());
    }

    @Override // c0d
    public final void m(ntf ntfVar) {
        tjf.e("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", ntfVar.equals(ntf.e));
    }

    @Override // c0d
    public final boolean n(int i, Bitmap bitmap, hy2 hy2Var) {
        this.g.getClass();
        return ((yj3) this.g).f(bitmap, hy2Var);
    }

    @Override // c0d
    public final boolean o() {
        return this.k;
    }

    @Override // c0d
    public final void p(yyb yybVar) {
        this.h = yybVar;
        szc szcVar = this.g;
        if (szcVar != null) {
            ((yj3) szcVar).j(yybVar);
        }
    }

    @Override // c0d
    public final void q(int i) {
        this.g.getClass();
        ((yj3) this.g).k();
    }

    @Override // c0d
    public final void release() {
        if (this.j) {
            return;
        }
        szc szcVar = this.g;
        if (szcVar != null) {
            ((yj3) szcVar).i();
        }
        this.j = true;
    }

    @Override // c0d
    public final void e() {
    }
}
