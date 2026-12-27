// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ha5 extends uvg {
    public final RenderNode a = tx1.r();
    public final Paint b = new Paint(1);
    public final /* synthetic */ ka5 c;

    public ha5(ka5 ka5Var) {
        this.c = ka5Var;
    }

    @Override // uvg
    public final void a(Rect rect, RectF rectF) {
        ka5 ka5Var = this.c;
        if (ka5Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = ka5Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            la5 la5Var = ka5Var.J;
            la5Var.getClass();
            LinearGradient l = ka5Var.l(la5Var, f, 0.0f, ka5Var.N, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            ka5Var.x = false;
        }
    }

    @Override // uvg
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // uvg
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // uvg
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // uvg
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
