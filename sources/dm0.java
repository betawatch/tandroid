// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dm0 extends e0e {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ gm0 g;
    public final mkb a = new mkb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public dm0(gm0 gm0Var) {
        this.g = gm0Var;
    }

    @Override // e0e
    public final void b(Canvas canvas, v25 v25Var) {
        v25 w = gm0.w(v25Var);
        gm0 gm0Var = this.g;
        c(canvas, lo2.k(gm0Var.y, (Color.alpha(gm0Var.y) == 255 || !(w instanceof x25)) ? 0 : ((x25) w).b));
    }

    public final void c(Canvas canvas, int i) {
        gm0 gm0Var = this.g;
        fm0 fm0Var = gm0Var.S;
        if (Color.alpha(i) == 0 && Color.alpha(gm0Var.x) == 0) {
            return;
        }
        if (fm0Var.e()) {
            float f = gm0Var.c / 255.0f;
            int p1 = wtb.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = wtb.p1(f * gm0Var.X, gm0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(gm0Var.V, 0.0f, gm0Var.W, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(fm0Var.k, paint);
            return;
        }
        mkb mkbVar = this.a;
        mkbVar.a = 0L;
        mkbVar.b = false;
        mkbVar.a(i);
        mkbVar.a(gm0Var.x);
        for (float f2 : fm0Var.b) {
            mkbVar.c(f2);
        }
        mkbVar.c(gm0Var.V);
        mkbVar.c(0.0f);
        mkbVar.c(gm0Var.W);
        long j = mkbVar.b ? -1L : mkbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = h1f.b(this.f, i, fm0Var.b, gm0Var.V, gm0Var.x, gm0Var.W, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = fm0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(gm0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
