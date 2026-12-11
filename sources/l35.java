// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class l35 implements q45, z35 {
    public final int a;
    public final /* synthetic */ m35 b;

    public l35(m35 m35Var, int i) {
        this.b = m35Var;
        this.a = i;
    }

    @Override // q45
    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // z35
    public final int a() {
        boolean c = ah4.c(this.a);
        m35 m35Var = this.b;
        return c ? m35Var.s : m35Var.q;
    }

    @Override // z35
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // z35
    public final int e() {
        boolean c = ah4.c(this.a);
        m35 m35Var = this.b;
        return c ? m35Var.n : m35Var.m;
    }

    @Override // z35
    public final int f() {
        boolean c = ah4.c(this.a);
        m35 m35Var = this.b;
        return c ? m35Var.r : m35Var.p;
    }

    @Override // z35
    public final boolean g() {
        return true;
    }
}
