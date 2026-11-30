// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class q05 extends ise {
    public final RenderNode a = xk1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ t05 c;

    public q05(t05 t05Var) {
        this.c = t05Var;
    }

    @Override // ise
    public final void a(Rect rect, RectF rectF) {
        t05 t05Var = this.c;
        if (t05Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = t05Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            u05 u05Var = t05Var.G;
            u05Var.getClass();
            LinearGradient l = t05Var.l(u05Var, f, 0.0f, t05Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            t05Var.x = false;
        }
    }

    @Override // ise
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // ise
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // ise
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // ise
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
