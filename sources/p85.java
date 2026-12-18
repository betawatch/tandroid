// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class p85 implements t95, c95 {
    public final int a;
    public final /* synthetic */ q85 b;

    public p85(q85 q85Var, int i) {
        this.b = q85Var;
        this.a = i;
    }

    @Override // c95
    public final int a() {
        boolean e = nk4.e(this.a);
        q85 q85Var = this.b;
        return e ? q85Var.s : q85Var.q;
    }

    @Override // c95
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // c95
    public final int e() {
        boolean e = nk4.e(this.a);
        q85 q85Var = this.b;
        return e ? q85Var.n : q85Var.m;
    }

    @Override // c95
    public final int f() {
        boolean e = nk4.e(this.a);
        q85 q85Var = this.b;
        return e ? q85Var.r : q85Var.p;
    }

    @Override // c95
    public final boolean g() {
        return true;
    }

    @Override // t95
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }
}
