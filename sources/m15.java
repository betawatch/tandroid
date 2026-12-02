// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class m15 extends qte {
    public final RenderNode a = jl1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ p15 c;

    public m15(p15 p15Var) {
        this.c = p15Var;
    }

    @Override // qte
    public final void a(Rect rect, RectF rectF) {
        p15 p15Var = this.c;
        if (p15Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = p15Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            q15 q15Var = p15Var.G;
            q15Var.getClass();
            LinearGradient l = p15Var.l(q15Var, f, 0.0f, p15Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            p15Var.x = false;
        }
    }

    @Override // qte
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // qte
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // qte
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // qte
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
