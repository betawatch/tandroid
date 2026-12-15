// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class c45 implements g55, p45 {
    public final int a;
    public final /* synthetic */ d45 b;

    public c45(d45 d45Var, int i) {
        this.b = d45Var;
        this.a = i;
    }

    @Override // g55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // p45
    public final int a() {
        boolean c = jo4.c(this.a);
        d45 d45Var = this.b;
        return c ? d45Var.s : d45Var.q;
    }

    @Override // p45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // p45
    public final int e() {
        boolean c = jo4.c(this.a);
        d45 d45Var = this.b;
        return c ? d45Var.n : d45Var.m;
    }

    @Override // p45
    public final int f() {
        boolean c = jo4.c(this.a);
        d45 d45Var = this.b;
        return c ? d45Var.r : d45Var.p;
    }

    @Override // p45
    public final boolean g() {
        return true;
    }
}
