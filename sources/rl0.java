// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rl0 extends ezd {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ ul0 g;
    public final tjb a = new tjb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public rl0(ul0 ul0Var) {
        this.g = ul0Var;
    }

    @Override // ezd
    public final void b(Canvas canvas, c25 c25Var) {
        c25 w = ul0.w(c25Var);
        ul0 ul0Var = this.g;
        c(canvas, yn2.k(ul0Var.y, (Color.alpha(ul0Var.y) == 255 || !(w instanceof e25)) ? 0 : ((e25) w).b));
    }

    public final void c(Canvas canvas, int i) {
        ul0 ul0Var = this.g;
        tl0 tl0Var = ul0Var.S;
        if (Color.alpha(i) == 0 && Color.alpha(ul0Var.x) == 0) {
            return;
        }
        if (tl0Var.e()) {
            float f = ul0Var.c / 255.0f;
            int p1 = ctb.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = ctb.p1(f * ul0Var.X, ul0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(ul0Var.V, 0.0f, ul0Var.W, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(tl0Var.k, paint);
            return;
        }
        tjb tjbVar = this.a;
        tjbVar.a = 0L;
        tjbVar.b = false;
        tjbVar.a(i);
        tjbVar.a(ul0Var.x);
        for (float f2 : tl0Var.b) {
            tjbVar.c(f2);
        }
        tjbVar.c(ul0Var.V);
        tjbVar.c(0.0f);
        tjbVar.c(ul0Var.W);
        long j = tjbVar.b ? -1L : tjbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = j0f.b(this.f, i, tl0Var.b, ul0Var.V, ul0Var.x, ul0Var.W, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = tl0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(ul0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
