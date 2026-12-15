// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class m45 extends wye {
    public final RenderNode a = iw1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ p45 c;

    public m45(p45 p45Var) {
        this.c = p45Var;
    }

    @Override // wye
    public final void a(Rect rect, RectF rectF) {
        p45 p45Var = this.c;
        if (p45Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = p45Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            q45 q45Var = p45Var.G;
            q45Var.getClass();
            LinearGradient l = p45Var.l(q45Var, f, 0.0f, p45Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            p45Var.x = false;
        }
    }

    @Override // wye
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // wye
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // wye
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // wye
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
