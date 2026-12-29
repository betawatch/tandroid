// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class r55 implements v65, e65 {
    public final int a;
    public final /* synthetic */ s55 b;

    public r55(s55 s55Var, int i) {
        this.b = s55Var;
        this.a = i;
    }

    @Override // e65
    public final int a() {
        boolean e = sh4.e(this.a);
        s55 s55Var = this.b;
        return e ? s55Var.s : s55Var.q;
    }

    @Override // e65
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // e65
    public final int e() {
        boolean e = sh4.e(this.a);
        s55 s55Var = this.b;
        return e ? s55Var.n : s55Var.m;
    }

    @Override // e65
    public final int f() {
        boolean e = sh4.e(this.a);
        s55 s55Var = this.b;
        return e ? s55Var.r : s55Var.p;
    }

    @Override // e65
    public final boolean h() {
        return true;
    }

    @Override // v65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }
}
