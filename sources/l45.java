// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class l45 implements p55, y45 {
    public final int a;
    public final /* synthetic */ m45 b;

    public l45(m45 m45Var, int i) {
        this.b = m45Var;
        this.a = i;
    }

    @Override // y45
    public final int a() {
        boolean c = ho4.c(this.a);
        m45 m45Var = this.b;
        return c ? m45Var.s : m45Var.q;
    }

    @Override // y45
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // p55
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // y45
    public final int g() {
        boolean c = ho4.c(this.a);
        m45 m45Var = this.b;
        return c ? m45Var.n : m45Var.m;
    }

    @Override // y45
    public final int h() {
        boolean c = ho4.c(this.a);
        m45 m45Var = this.b;
        return c ? m45Var.r : m45Var.p;
    }

    @Override // y45
    public final boolean i() {
        return true;
    }
}
