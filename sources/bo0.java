// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bo0 extends c0g {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ eo0 g;
    public final mxb a = new mxb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public bo0(eo0 eo0Var) {
        this.g = eo0Var;
    }

    @Override // c0g
    public final void b(Canvas canvas, va5 va5Var) {
        va5 w = eo0.w(va5Var);
        eo0 eo0Var = this.g;
        c(canvas, fr2.l(eo0Var.y, (Color.alpha(eo0Var.y) == 255 || !(w instanceof ab5)) ? 0 : ((ab5) w).b));
    }

    public final void c(Canvas canvas, int i) {
        eo0 eo0Var = this.g;
        do0 do0Var = eo0Var.V;
        if (Color.alpha(i) == 0 && Color.alpha(eo0Var.x) == 0) {
            return;
        }
        if (do0Var.e()) {
            float f = eo0Var.c / 255.0f;
            int q1 = fqd.q1(f, i);
            Paint paint = this.b;
            paint.setColor(q1);
            int q12 = fqd.q1(f * eo0Var.a0, eo0Var.x);
            if (Color.alpha(q12) != 0) {
                paint.setShadowLayer(eo0Var.Y, 0.0f, eo0Var.Z, q12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(do0Var.k, paint);
            return;
        }
        mxb mxbVar = this.a;
        mxbVar.a = 0L;
        mxbVar.b = false;
        mxbVar.a(i);
        mxbVar.a(eo0Var.x);
        for (float f2 : do0Var.b) {
            mxbVar.c(f2);
        }
        mxbVar.c(eo0Var.Y);
        mxbVar.c(0.0f);
        mxbVar.c(eo0Var.Z);
        long j = mxbVar.b ? -1L : mxbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = b1h.b(this.f, i, do0Var.b, eo0Var.Y, eo0Var.x, eo0Var.Z, Color.alpha(i) == 255 ? i : 1);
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
