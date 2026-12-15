// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class om0 extends r4e {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ rm0 g;
    public final xob a = new xob();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public om0(rm0 rm0Var) {
        this.g = rm0Var;
    }

    @Override // r4e
    public final void b(Canvas canvas, g55 g55Var) {
        g55 w = rm0.w(g55Var);
        rm0 rm0Var = this.g;
        c(canvas, hp2.k(rm0Var.y, (Color.alpha(rm0Var.y) == 255 || !(w instanceof l55)) ? 0 : ((l55) w).b));
    }

    public final void c(Canvas canvas, int i) {
        rm0 rm0Var = this.g;
        qm0 qm0Var = rm0Var.T;
        if (Color.alpha(i) == 0 && Color.alpha(rm0Var.x) == 0) {
            return;
        }
        if (qm0Var.e()) {
            float f = rm0Var.c / 255.0f;
            int p1 = gyb.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = gyb.p1(f * rm0Var.Z, rm0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(rm0Var.W, rm0Var.X, rm0Var.Y, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(qm0Var.k, paint);
            return;
        }
        xob xobVar = this.a;
        xobVar.a = 0L;
        xobVar.b = false;
        xobVar.a(i);
        xobVar.a(rm0Var.x);
        for (float f2 : qm0Var.b) {
            xobVar.c(f2);
        }
        xobVar.c(rm0Var.W);
        xobVar.c(rm0Var.X);
        xobVar.c(rm0Var.Y);
        long j = xobVar.b ? -1L : xobVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = z5f.b(this.f, i, qm0Var.b, rm0Var.W, rm0Var.x, rm0Var.X, rm0Var.Y, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = qm0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(rm0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
