// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class eo0 extends wge {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ ho0 g;
    public final txb a = new txb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public eo0(ho0 ho0Var) {
        this.g = ho0Var;
    }

    @Override // wge
    public final void b(Canvas canvas, ab5 ab5Var) {
        ab5 w = ho0.w(ab5Var);
        ho0 ho0Var = this.g;
        c(canvas, mr2.l(ho0Var.y, (Color.alpha(ho0Var.y) == 255 || !(w instanceof fb5)) ? 0 : ((fb5) w).b));
    }

    public final void c(Canvas canvas, int i) {
        ho0 ho0Var = this.g;
        go0 go0Var = ho0Var.V;
        if (Color.alpha(i) == 0 && Color.alpha(ho0Var.x) == 0) {
            return;
        }
        if (go0Var.e()) {
            float f = ho0Var.c / 255.0f;
            int q1 = d7c.q1(f, i);
            Paint paint = this.b;
            paint.setColor(q1);
            int q12 = d7c.q1(f * ho0Var.a0, ho0Var.x);
            if (Color.alpha(q12) != 0) {
                paint.setShadowLayer(ho0Var.Y, 0.0f, ho0Var.Z, q12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(go0Var.k, paint);
            return;
        }
        txb txbVar = this.a;
        txbVar.a = 0L;
        txbVar.b = false;
        txbVar.a(i);
        txbVar.a(ho0Var.x);
        for (float f2 : go0Var.b) {
            txbVar.c(f2);
        }
        txbVar.c(ho0Var.Y);
        txbVar.c(0.0f);
        txbVar.c(ho0Var.Z);
        long j = txbVar.b ? -1L : txbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = xhf.b(this.f, i, go0Var.b, ho0Var.Y, ho0Var.x, ho0Var.Z, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = go0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(ho0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
