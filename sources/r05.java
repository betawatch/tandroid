// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class r05 extends bre {
    public final RenderNode a = vl1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ u05 c;

    public r05(u05 u05Var) {
        this.c = u05Var;
    }

    @Override // bre
    public final void a(Rect rect, RectF rectF) {
        u05 u05Var = this.c;
        if (u05Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = u05Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            v05 v05Var = u05Var.G;
            v05Var.getClass();
            LinearGradient l = u05Var.l(v05Var, f, 0.0f, u05Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            u05Var.x = false;
        }
    }

    @Override // bre
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // bre
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // bre
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // bre
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
