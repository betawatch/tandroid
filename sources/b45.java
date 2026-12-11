// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class b45 extends xwe {
    public final RenderNode a = em1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ e45 c;

    public b45(e45 e45Var) {
        this.c = e45Var;
    }

    @Override // xwe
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

    @Override // xwe
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // xwe
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // xwe
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // xwe
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
