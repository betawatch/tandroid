// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class b45 extends fxe {
    public final RenderNode a = hm1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ e45 c;

    public b45(e45 e45Var) {
        this.c = e45Var;
    }

    @Override // fxe
    public final void a(Rect rect, RectF rectF) {
        e45 e45Var = this.c;
        if (e45Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = e45Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            f45 f45Var = e45Var.G;
            f45Var.getClass();
            LinearGradient l = e45Var.l(f45Var, f, 0.0f, e45Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            e45Var.x = false;
        }
    }

    @Override // fxe
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // fxe
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // fxe
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // fxe
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
