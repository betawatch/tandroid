// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class a55 extends j2f {
    public final RenderNode a = bw1.r();
    public final Paint b = new Paint(1);
    public final /* synthetic */ d55 c;

    public a55(d55 d55Var) {
        this.c = d55Var;
    }

    @Override // j2f
    public final void a(Rect rect, RectF rectF) {
        d55 d55Var = this.c;
        if (d55Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = d55Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            e55 e55Var = d55Var.G;
            e55Var.getClass();
            LinearGradient l = d55Var.l(e55Var, f, 0.0f, d55Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            d55Var.x = false;
        }
    }

    @Override // j2f
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // j2f
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // j2f
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // j2f
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
