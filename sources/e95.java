// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class e95 extends aaf {
    public final RenderNode a = bx1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ h95 c;

    public e95(h95 h95Var) {
        this.c = h95Var;
    }

    @Override // aaf
    public final void a(Rect rect, RectF rectF) {
        h95 h95Var = this.c;
        if (h95Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = h95Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            i95 i95Var = h95Var.J;
            i95Var.getClass();
            LinearGradient l = h95Var.l(i95Var, f, 0.0f, h95Var.N, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            h95Var.x = false;
        }
    }

    @Override // aaf
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // aaf
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // aaf
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // aaf
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
