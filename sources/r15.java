// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class r15 implements w25, f25 {
    public final int a;
    public final /* synthetic */ s15 b;

    public r15(s15 s15Var, int i) {
        this.b = s15Var;
        this.a = i;
    }

    @Override // f25
    public final int a() {
        boolean c = jg4.c(this.a);
        s15 s15Var = this.b;
        return c ? s15Var.s : s15Var.q;
    }

    @Override // f25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // w25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // f25
    public final int f() {
        boolean c = jg4.c(this.a);
        s15 s15Var = this.b;
        return c ? s15Var.n : s15Var.m;
    }

    @Override // f25
    public final int g() {
        boolean c = jg4.c(this.a);
        s15 s15Var = this.b;
        return c ? s15Var.r : s15Var.p;
    }

    @Override // f25
    public final boolean h() {
        return true;
    }
}
