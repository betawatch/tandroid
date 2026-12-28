// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class f65 extends tmh {
    public final RenderNode a = aw1.r();
    public final Paint b = new Paint(1);
    public final /* synthetic */ i65 c;

    public f65(i65 i65Var) {
        this.c = i65Var;
    }

    @Override // tmh
    public final void a(Rect rect, RectF rectF) {
        i65 i65Var = this.c;
        if (i65Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = i65Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            j65 j65Var = i65Var.J;
            j65Var.getClass();
            LinearGradient l = i65Var.l(j65Var, f, 0.0f, i65Var.N, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            i65Var.x = false;
        }
    }

    @Override // tmh
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // tmh
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // tmh
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // tmh
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
