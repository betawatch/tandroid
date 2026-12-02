// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class h25 extends pue {
    public final RenderNode a = wl1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ k25 c;

    public h25(k25 k25Var) {
        this.c = k25Var;
    }

    @Override // pue
    public final void a(Rect rect, RectF rectF) {
        k25 k25Var = this.c;
        if (k25Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = k25Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            l25 l25Var = k25Var.G;
            l25Var.getClass();
            LinearGradient l = k25Var.l(l25Var, f, 0.0f, k25Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            k25Var.x = false;
        }
    }

    @Override // pue
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // pue
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // pue
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // pue
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
