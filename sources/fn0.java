// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fn0 extends zvg {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ in0 g;
    public final epb a = new epb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public fn0(in0 in0Var) {
        this.g = in0Var;
    }

    @Override // zvg
    public final void b(Canvas canvas, v65 v65Var) {
        v65 w = in0.w(v65Var);
        in0 in0Var = this.g;
        c(canvas, so2.l(in0Var.y, (Color.alpha(in0Var.y) == 255 || !(w instanceof a75)) ? 0 : ((a75) w).b));
    }

    public final void c(Canvas canvas, int i) {
        in0 in0Var = this.g;
        hn0 hn0Var = in0Var.V;
        if (Color.alpha(i) == 0 && Color.alpha(in0Var.x) == 0) {
            return;
        }
        if (hn0Var.e()) {
            float f = in0Var.c / 255.0f;
            int q1 = yle.q1(f, i);
            Paint paint = this.b;
            paint.setColor(q1);
            int q12 = yle.q1(f * in0Var.a0, in0Var.x);
            if (Color.alpha(q12) != 0) {
                paint.setShadowLayer(in0Var.Y, 0.0f, in0Var.Z, q12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(hn0Var.k, paint);
            return;
        }
        epb epbVar = this.a;
        epbVar.a = 0L;
        epbVar.b = false;
        epbVar.a(i);
        epbVar.a(in0Var.x);
        for (float f2 : hn0Var.b) {
            epbVar.c(f2);
        }
        epbVar.c(in0Var.Y);
        epbVar.c(0.0f);
        epbVar.c(in0Var.Z);
        long j = epbVar.b ? -1L : epbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = axh.b(this.f, i, hn0Var.b, in0Var.Y, in0Var.x, in0Var.Z, Color.alpha(i) == 255 ? i : 1);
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
