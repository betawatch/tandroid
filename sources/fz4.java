// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class fz4 implements j05, tz4 {
    public final int a;
    public final /* synthetic */ gz4 b;

    public fz4(gz4 gz4Var, int i) {
        this.b = gz4Var;
        this.a = i;
    }

    @Override // tz4
    public final int a() {
        boolean c = me4.c(this.a);
        gz4 gz4Var = this.b;
        return c ? gz4Var.s : gz4Var.q;
    }

    @Override // tz4
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // j05
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // tz4
    public final int f() {
        boolean c = me4.c(this.a);
        gz4 gz4Var = this.b;
        return c ? gz4Var.n : gz4Var.m;
    }

    @Override // tz4
    public final int g() {
        boolean c = me4.c(this.a);
        gz4 gz4Var = this.b;
        return c ? gz4Var.r : gz4Var.p;
    }

    @Override // tz4
    public final boolean h() {
        return true;
    }
}
