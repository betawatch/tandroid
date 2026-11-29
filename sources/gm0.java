// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gm0 extends owd {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ jm0 g;
    public final rhb a = new rhb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public gm0(jm0 jm0Var) {
        this.g = jm0Var;
    }

    @Override // owd
    public final void b(Canvas canvas, f15 f15Var) {
        f15 w = jm0.w(f15Var);
        jm0 jm0Var = this.g;
        c(canvas, co2.l(jm0Var.y, (Color.alpha(jm0Var.y) == 255 || !(w instanceof h15)) ? 0 : ((h15) w).b));
    }

    public final void c(Canvas canvas, int i) {
        jm0 jm0Var = this.g;
        im0 im0Var = jm0Var.S;
        if (Color.alpha(i) == 0 && Color.alpha(jm0Var.x) == 0) {
            return;
        }
        if (im0Var.e()) {
            float f = jm0Var.c / 255.0f;
            int p1 = brb.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = brb.p1(f * jm0Var.X, jm0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(jm0Var.V, 0.0f, jm0Var.W, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(im0Var.k, paint);
            return;
        }
        rhb rhbVar = this.a;
        rhbVar.a = 0L;
        rhbVar.b = false;
        rhbVar.a(i);
        rhbVar.a(jm0Var.x);
        for (float f2 : im0Var.b) {
            rhbVar.c(f2);
        }
        rhbVar.c(jm0Var.V);
        rhbVar.c(0.0f);
        rhbVar.c(jm0Var.W);
        long j = rhbVar.b ? -1L : rhbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = wxe.b(this.f, i, im0Var.b, jm0Var.V, jm0Var.x, jm0Var.W, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = im0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(jm0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
