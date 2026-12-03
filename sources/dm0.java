// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dm0 extends f0e {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ gm0 g;
    public final nkb a = new nkb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public dm0(gm0 gm0Var) {
        this.g = gm0Var;
    }

    @Override // f0e
    public final void b(Canvas canvas, w25 w25Var) {
        w25 w = gm0.w(w25Var);
        gm0 gm0Var = this.g;
        c(canvas, lo2.k(gm0Var.y, (Color.alpha(gm0Var.y) == 255 || !(w instanceof y25)) ? 0 : ((y25) w).b));
    }

    public final void c(Canvas canvas, int i) {
        gm0 gm0Var = this.g;
        fm0 fm0Var = gm0Var.S;
        if (Color.alpha(i) == 0 && Color.alpha(gm0Var.x) == 0) {
            return;
        }
        if (fm0Var.e()) {
            float f = gm0Var.c / 255.0f;
            int p1 = xtb.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = xtb.p1(f * gm0Var.X, gm0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(gm0Var.V, 0.0f, gm0Var.W, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(fm0Var.k, paint);
            return;
        }
        nkb nkbVar = this.a;
        nkbVar.a = 0L;
        nkbVar.b = false;
        nkbVar.a(i);
        nkbVar.a(gm0Var.x);
        for (float f2 : fm0Var.b) {
            nkbVar.c(f2);
        }
        nkbVar.c(gm0Var.V);
        nkbVar.c(0.0f);
        nkbVar.c(gm0Var.W);
        long j = nkbVar.b ? -1L : nkbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = i1f.b(this.f, i, fm0Var.b, gm0Var.V, gm0Var.x, gm0Var.W, Color.alpha(i) == 255 ? i : 1);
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
