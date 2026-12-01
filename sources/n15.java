// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class n15 extends pte {
    public final RenderNode a = jl1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ q15 c;

    public n15(q15 q15Var) {
        this.c = q15Var;
    }

    @Override // pte
    public final void a(Rect rect, RectF rectF) {
        q15 q15Var = this.c;
        if (q15Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = q15Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            r15 r15Var = q15Var.G;
            r15Var.getClass();
            LinearGradient l = q15Var.l(r15Var, f, 0.0f, q15Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            q15Var.x = false;
        }
    }

    @Override // pte
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // pte
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // pte
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // pte
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
