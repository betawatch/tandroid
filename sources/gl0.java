// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gl0 extends zvd {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ jl0 g;
    public final hhb a = new hhb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public gl0(jl0 jl0Var) {
        this.g = jl0Var;
    }

    @Override // zvd
    public final void b(Canvas canvas, j05 j05Var) {
        j05 w = jl0.w(j05Var);
        jl0 jl0Var = this.g;
        c(canvas, en2.k(jl0Var.y, (Color.alpha(jl0Var.y) == 255 || !(w instanceof l05)) ? 0 : ((l05) w).b));
    }

    public final void c(Canvas canvas, int i) {
        jl0 jl0Var = this.g;
        il0 il0Var = jl0Var.S;
        if (Color.alpha(i) == 0 && Color.alpha(jl0Var.x) == 0) {
            return;
        }
        if (il0Var.e()) {
            float f = jl0Var.c / 255.0f;
            int p1 = pqb.p1(f, i);
            Paint paint = this.b;
            paint.setColor(p1);
            int p12 = pqb.p1(f * jl0Var.X, jl0Var.x);
            if (Color.alpha(p12) != 0) {
                paint.setShadowLayer(jl0Var.V, 0.0f, jl0Var.W, p12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(il0Var.k, paint);
            return;
        }
        hhb hhbVar = this.a;
        hhbVar.a = 0L;
        hhbVar.b = false;
        hhbVar.a(i);
        hhbVar.a(jl0Var.x);
        for (float f2 : il0Var.b) {
            hhbVar.c(f2);
        }
        hhbVar.c(jl0Var.V);
        hhbVar.c(0.0f);
        hhbVar.c(jl0Var.W);
        long j = hhbVar.b ? -1L : hhbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = kxe.b(this.f, i, il0Var.b, jl0Var.V, jl0Var.x, jl0Var.W, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = il0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(jl0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
