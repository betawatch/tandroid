// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class a25 implements f35, o25 {
    public final int a;
    public final /* synthetic */ b25 b;

    public a25(b25 b25Var, int i) {
        this.b = b25Var;
        this.a = i;
    }

    @Override // o25
    public final int a() {
        boolean c = tg4.c(this.a);
        b25 b25Var = this.b;
        return c ? b25Var.s : b25Var.q;
    }

    @Override // o25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // f35
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // o25
    public final int f() {
        boolean c = tg4.c(this.a);
        b25 b25Var = this.b;
        return c ? b25Var.n : b25Var.m;
    }

    @Override // o25
    public final int g() {
        boolean c = tg4.c(this.a);
        b25 b25Var = this.b;
        return c ? b25Var.r : b25Var.p;
    }

    @Override // o25
    public final boolean h() {
        return true;
    }
}
