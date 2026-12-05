// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class em0 extends u1e {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ hm0 g;
    public final amb a = new amb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public em0(hm0 hm0Var) {
        this.g = hm0Var;
    }

    @Override // u1e
    public final void b(Canvas canvas, f35 f35Var) {
        f35 w = hm0.w(f35Var);
        hm0 hm0Var = this.g;
        c(canvas, mo2.k(hm0Var.y, (Color.alpha(hm0Var.y) == 255 || !(w instanceof h35)) ? 0 : ((h35) w).b));
    }

    public final void c(Canvas canvas, int i) {
        hm0 hm0Var = this.g;
        gm0 gm0Var = hm0Var.S;
        if (Color.alpha(i) == 0 && Color.alpha(hm0Var.x) == 0) {
            return;
        }
        if (gm0Var.e()) {
            float f = hm0Var.c / 255.0f;
            int p1 = lvb.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = lvb.p1(f * hm0Var.X, hm0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(hm0Var.V, 0.0f, hm0Var.W, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(gm0Var.k, paint);
            return;
        }
        amb ambVar = this.a;
        ambVar.a = 0L;
        ambVar.b = false;
        ambVar.a(i);
        ambVar.a(hm0Var.x);
        for (float f2 : gm0Var.b) {
            ambVar.c(f2);
        }
        ambVar.c(hm0Var.V);
        ambVar.c(0.0f);
        ambVar.c(hm0Var.W);
        long j = ambVar.b ? -1L : ambVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = a3f.b(this.f, i, gm0Var.b, hm0Var.V, hm0Var.x, hm0Var.W, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = gm0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(hm0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
