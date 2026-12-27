// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ga5 extends jug {
    public final RenderNode a = sx1.r();
    public final Paint b = new Paint(1);
    public final /* synthetic */ ja5 c;

    public ga5(ja5 ja5Var) {
        this.c = ja5Var;
    }

    @Override // jug
    public final void a(Rect rect, RectF rectF) {
        ja5 ja5Var = this.c;
        if (ja5Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = ja5Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            ka5 ka5Var = ja5Var.J;
            ka5Var.getClass();
            LinearGradient l = ja5Var.l(ka5Var, f, 0.0f, ja5Var.N, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            ja5Var.x = false;
        }
    }

    @Override // jug
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // jug
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // jug
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // jug
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
