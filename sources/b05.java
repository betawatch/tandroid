// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class b05 implements f15, p05 {
    public final int a;
    public final /* synthetic */ c05 b;

    public b05(c05 c05Var, int i) {
        this.b = c05Var;
        this.a = i;
    }

    @Override // p05
    public final int a() {
        boolean c = te4.c(this.a);
        c05 c05Var = this.b;
        return c ? c05Var.s : c05Var.q;
    }

    @Override // p05
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // f15
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // p05
    public final int f() {
        boolean c = te4.c(this.a);
        c05 c05Var = this.b;
        return c ? c05Var.n : c05Var.m;
    }

    @Override // p05
    public final int g() {
        boolean c = te4.c(this.a);
        c05 c05Var = this.b;
        return c ? c05Var.r : c05Var.p;
    }

    @Override // p05
    public final boolean h() {
        return true;
    }
}
