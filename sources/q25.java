// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class q25 extends ewe {
    public final RenderNode a = wl1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ t25 c;

    public q25(t25 t25Var) {
        this.c = t25Var;
    }

    @Override // ewe
    public final void a(Rect rect, RectF rectF) {
        t25 t25Var = this.c;
        if (t25Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = t25Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            u25 u25Var = t25Var.G;
            u25Var.getClass();
            LinearGradient l = t25Var.l(u25Var, f, 0.0f, t25Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            t25Var.x = false;
        }
    }

    @Override // ewe
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // ewe
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // ewe
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // ewe
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
