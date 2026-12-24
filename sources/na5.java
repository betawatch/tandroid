// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class na5 extends ncf {
    public final RenderNode a = ay1.r();
    public final Paint b = new Paint(1);
    public final /* synthetic */ qa5 c;

    public na5(qa5 qa5Var) {
        this.c = qa5Var;
    }

    @Override // ncf
    public final void a(Rect rect, RectF rectF) {
        qa5 qa5Var = this.c;
        if (qa5Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = qa5Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            ra5 ra5Var = qa5Var.J;
            ra5Var.getClass();
            LinearGradient l = qa5Var.l(ra5Var, f, 0.0f, qa5Var.N, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            qa5Var.x = false;
        }
    }

    @Override // ncf
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // ncf
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // ncf
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // ncf
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
