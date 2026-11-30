// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class a05 implements e15, o05 {
    public final int a;
    public final /* synthetic */ b05 b;

    public a05(b05 b05Var, int i) {
        this.b = b05Var;
        this.a = i;
    }

    @Override // o05
    public final int a() {
        boolean c = se4.c(this.a);
        b05 b05Var = this.b;
        return c ? b05Var.s : b05Var.q;
    }

    @Override // o05
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // e15
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // o05
    public final int f() {
        boolean c = se4.c(this.a);
        b05 b05Var = this.b;
        return c ? b05Var.n : b05Var.m;
    }

    @Override // o05
    public final int g() {
        boolean c = se4.c(this.a);
        b05 b05Var = this.b;
        return c ? b05Var.r : b05Var.p;
    }

    @Override // o05
    public final boolean h() {
        return true;
    }
}
