// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gz8 implements f35, o25 {
    public final jm0 a;

    public gz8(jm0 jm0Var) {
        this.a = jm0Var;
    }

    @Override // o25
    public final int a() {
        return ((o25) b()).a();
    }

    public final f35 b() {
        e35 f = n25.f();
        boolean z = f.a;
        jm0 jm0Var = this.a;
        return !z ? jm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? jm0Var.b : jm0Var.a;
    }

    @Override // o25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((o25) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // f35
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override // o25
    public final int f() {
        return ((o25) b()).f();
    }

    @Override // o25
    public final int g() {
        return ((o25) b()).g();
    }

    @Override // o25
    public final boolean h() {
        f35 b = b();
        return (b instanceof o25) && ((o25) b).h();
    }
}
