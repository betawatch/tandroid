// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class g65 extends iqh {
    public final RenderNode a = aw1.r();
    public final Paint b = new Paint(1);
    public final /* synthetic */ j65 c;

    public g65(j65 j65Var) {
        this.c = j65Var;
    }

    @Override // iqh
    public final void a(Rect rect, RectF rectF) {
        j65 j65Var = this.c;
        if (j65Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = j65Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            k65 k65Var = j65Var.J;
            k65Var.getClass();
            LinearGradient l = j65Var.l(k65Var, f, 0.0f, j65Var.N, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            j65Var.x = false;
        }
    }

    @Override // iqh
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // iqh
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // iqh
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // iqh
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
