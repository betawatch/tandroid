// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class o45 extends gze {
    public final RenderNode a = iw1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ r45 c;

    public o45(r45 r45Var) {
        this.c = r45Var;
    }

    @Override // gze
    public final void a(Rect rect, RectF rectF) {
        r45 r45Var = this.c;
        if (r45Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = r45Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            s45 s45Var = r45Var.G;
            s45Var.getClass();
            LinearGradient l = r45Var.l(s45Var, f, 0.0f, r45Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            r45Var.x = false;
        }
    }

    @Override // gze
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // gze
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // gze
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // gze
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
