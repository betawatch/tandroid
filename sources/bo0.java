// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bo0 extends l1g {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ eo0 g;
    public final tyb a = new tyb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public bo0(eo0 eo0Var) {
        this.g = eo0Var;
    }

    @Override // l1g
    public final void b(Canvas canvas, wa5 wa5Var) {
        wa5 w = eo0.w(wa5Var);
        eo0 eo0Var = this.g;
        c(canvas, gr2.l(eo0Var.y, (Color.alpha(eo0Var.y) == 255 || !(w instanceof bb5)) ? 0 : ((bb5) w).b));
    }

    public final void c(Canvas canvas, int i) {
        eo0 eo0Var = this.g;
        do0 do0Var = eo0Var.V;
        if (Color.alpha(i) == 0 && Color.alpha(eo0Var.x) == 0) {
            return;
        }
        if (do0Var.e()) {
            float f = eo0Var.c / 255.0f;
            int q1 = ord.q1(f, i);
            Paint paint = this.b;
            paint.setColor(q1);
            int q12 = ord.q1(f * eo0Var.a0, eo0Var.x);
            if (Color.alpha(q12) != 0) {
                paint.setShadowLayer(eo0Var.Y, 0.0f, eo0Var.Z, q12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(do0Var.k, paint);
            return;
        }
        tyb tybVar = this.a;
        tybVar.a = 0L;
        tybVar.b = false;
        tybVar.a(i);
        tybVar.a(eo0Var.x);
        for (float f2 : do0Var.b) {
            tybVar.c(f2);
        }
        tybVar.c(eo0Var.Y);
        tybVar.c(0.0f);
        tybVar.c(eo0Var.Z);
        long j = tybVar.b ? -1L : tybVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = m2h.b(this.f, i, do0Var.b, eo0Var.Y, eo0Var.x, eo0Var.Z, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = do0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(eo0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
