// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class b15 implements f25, o15 {
    public final int a;
    public final /* synthetic */ c15 b;

    public b15(c15 c15Var, int i) {
        this.b = c15Var;
        this.a = i;
    }

    @Override // o15
    public final int a() {
        boolean d = vd4.d(this.a);
        c15 c15Var = this.b;
        return d ? c15Var.s : c15Var.q;
    }

    @Override // o15
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // f25
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }

    @Override // o15
    public final int g() {
        boolean d = vd4.d(this.a);
        c15 c15Var = this.b;
        return d ? c15Var.n : c15Var.m;
    }

    @Override // o15
    public final int h() {
        boolean d = vd4.d(this.a);
        c15 c15Var = this.b;
        return d ? c15Var.r : c15Var.p;
    }

    @Override // o15
    public final boolean i() {
        return true;
    }
}
