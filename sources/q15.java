// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class q15 extends oyh {
    public final RenderNode a = mu1.r();
    public final Paint b = new Paint(1);
    public final /* synthetic */ t15 c;

    public q15(t15 t15Var) {
        this.c = t15Var;
    }

    @Override // oyh
    public final void a(Rect rect, RectF rectF) {
        t15 t15Var = this.c;
        if (t15Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = t15Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            u15 u15Var = t15Var.J;
            u15Var.getClass();
            LinearGradient l = t15Var.l(u15Var, f, 0.0f, t15Var.N, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            t15Var.x = false;
        }
    }

    @Override // oyh
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // oyh
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // oyh
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // oyh
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
