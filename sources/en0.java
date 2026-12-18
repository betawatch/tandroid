// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class en0 extends ife {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ hn0 g;
    public final xwb a = new xwb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public en0(hn0 hn0Var) {
        this.g = hn0Var;
    }

    @Override // ife
    public final void b(Canvas canvas, t95 t95Var) {
        t95 w = hn0.w(t95Var);
        hn0 hn0Var = this.g;
        c(canvas, lq2.k(hn0Var.y, (Color.alpha(hn0Var.y) == 255 || !(w instanceof y95)) ? 0 : ((y95) w).b));
    }

    public final void c(Canvas canvas, int i) {
        hn0 hn0Var = this.g;
        gn0 gn0Var = hn0Var.W;
        if (Color.alpha(i) == 0 && Color.alpha(hn0Var.x) == 0) {
            return;
        }
        if (gn0Var.e()) {
            float f = hn0Var.c / 255.0f;
            int p1 = j6c.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = j6c.p1(f * hn0Var.c0, hn0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(hn0Var.Z, hn0Var.a0, hn0Var.b0, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(gn0Var.k, paint);
            return;
        }
        xwb xwbVar = this.a;
        xwbVar.a = 0L;
        xwbVar.b = false;
        xwbVar.a(i);
        xwbVar.a(hn0Var.x);
        for (float f2 : gn0Var.b) {
            xwbVar.c(f2);
        }
        xwbVar.c(hn0Var.Z);
        xwbVar.c(hn0Var.a0);
        xwbVar.c(hn0Var.b0);
        long j = xwbVar.b ? -1L : xwbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = sgf.b(this.f, i, gn0Var.b, hn0Var.Z, hn0Var.x, hn0Var.a0, hn0Var.b0, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = gn0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(hn0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
