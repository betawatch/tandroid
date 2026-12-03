// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class i25 extends oue {
    public final RenderNode a = xl1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ l25 c;

    public i25(l25 l25Var) {
        this.c = l25Var;
    }

    @Override // oue
    public final void a(Rect rect, RectF rectF) {
        l25 l25Var = this.c;
        if (l25Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = l25Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            m25 m25Var = l25Var.G;
            m25Var.getClass();
            LinearGradient l = l25Var.l(m25Var, f, 0.0f, l25Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            l25Var.x = false;
        }
    }

    @Override // oue
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // oue
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // oue
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // oue
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
