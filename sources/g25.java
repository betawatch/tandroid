// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class g25 extends oue {
    public final RenderNode a = wl1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ j25 c;

    public g25(j25 j25Var) {
        this.c = j25Var;
    }

    @Override // oue
    public final void a(Rect rect, RectF rectF) {
        j25 j25Var = this.c;
        if (j25Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = j25Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            k25 k25Var = j25Var.G;
            k25Var.getClass();
            LinearGradient l = j25Var.l(k25Var, f, 0.0f, j25Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            j25Var.x = false;
        }
    }

    @Override // oue
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // oue
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // oue
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // oue
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
