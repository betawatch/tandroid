// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class r45 extends kze {
    public final RenderNode a = iw1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ u45 c;

    public r45(u45 u45Var) {
        this.c = u45Var;
    }

    @Override // kze
    public final void a(Rect rect, RectF rectF) {
        u45 u45Var = this.c;
        if (u45Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = u45Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            v45 v45Var = u45Var.G;
            v45Var.getClass();
            LinearGradient l = u45Var.l(v45Var, f, 0.0f, u45Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            u45Var.x = false;
        }
    }

    @Override // kze
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // kze
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // kze
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // kze
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
