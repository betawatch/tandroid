// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class l35 implements q45, z35 {
    public final int a;
    public final /* synthetic */ m35 b;

    public l35(m35 m35Var, int i) {
        this.b = m35Var;
        this.a = i;
    }

    @Override // q45
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // z35
    public final int a() {
        boolean c = bh4.c(this.a);
        m35 m35Var = this.b;
        return c ? m35Var.s : m35Var.q;
    }

    @Override // z35
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // z35
    public final int e() {
        boolean c = bh4.c(this.a);
        m35 m35Var = this.b;
        return c ? m35Var.n : m35Var.m;
    }

    @Override // z35
    public final int f() {
        boolean c = bh4.c(this.a);
        m35 m35Var = this.b;
        return c ? m35Var.r : m35Var.p;
    }

    @Override // z35
    public final boolean g() {
        return true;
    }
}
