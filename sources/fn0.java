// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fn0 extends fsg {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ in0 g;
    public final wmb a = new wmb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public fn0(in0 in0Var) {
        this.g = in0Var;
    }

    @Override // fsg
    public final void b(Canvas canvas, u65 u65Var) {
        u65 w = in0.w(u65Var);
        in0 in0Var = this.g;
        c(canvas, ro2.l(in0Var.y, (Color.alpha(in0Var.y) == 255 || !(w instanceof z65)) ? 0 : ((z65) w).b));
    }

    public final void c(Canvas canvas, int i) {
        in0 in0Var = this.g;
        hn0 hn0Var = in0Var.V;
        if (Color.alpha(i) == 0 && Color.alpha(in0Var.x) == 0) {
            return;
        }
        if (hn0Var.e()) {
            float f = in0Var.c / 255.0f;
            int q1 = aje.q1(f, i);
            Paint paint = this.b;
            paint.setColor(q1);
            int q12 = aje.q1(f * in0Var.a0, in0Var.x);
            if (Color.alpha(q12) != 0) {
                paint.setShadowLayer(in0Var.Y, 0.0f, in0Var.Z, q12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(hn0Var.k, paint);
            return;
        }
        wmb wmbVar = this.a;
        wmbVar.a = 0L;
        wmbVar.b = false;
        wmbVar.a(i);
        wmbVar.a(in0Var.x);
        for (float f2 : hn0Var.b) {
            wmbVar.c(f2);
        }
        wmbVar.c(in0Var.Y);
        wmbVar.c(0.0f);
        wmbVar.c(in0Var.Z);
        long j = wmbVar.b ? -1L : wmbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = hth.b(this.f, i, hn0Var.b, in0Var.Y, in0Var.x, in0Var.Z, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = hn0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(in0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
