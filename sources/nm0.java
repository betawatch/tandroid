// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nm0 extends s2e {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ qm0 g;
    public final enb a = new enb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public nm0(qm0 qm0Var) {
        this.g = qm0Var;
    }

    @Override // s2e
    public final void b(Canvas canvas, q45 q45Var) {
        q45 w = qm0.w(q45Var);
        qm0 qm0Var = this.g;
        c(canvas, vo2.k(qm0Var.y, (Color.alpha(qm0Var.y) == 255 || !(w instanceof s45)) ? 0 : ((s45) w).b));
    }

    public final void c(Canvas canvas, int i) {
        qm0 qm0Var = this.g;
        pm0 pm0Var = qm0Var.T;
        if (Color.alpha(i) == 0 && Color.alpha(qm0Var.x) == 0) {
            return;
        }
        if (pm0Var.e()) {
            float f = qm0Var.c / 255.0f;
            int r1 = nwb.r1(f, i);
            Paint paint = this.b;
            paint.setColor(r1);
            int r12 = nwb.r1(f * qm0Var.Z, qm0Var.x);
            if (Color.alpha(r12) != 0) {
                paint.setShadowLayer(qm0Var.W, qm0Var.X, qm0Var.Y, r12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(pm0Var.k, paint);
            return;
        }
        enb enbVar = this.a;
        enbVar.a = 0L;
        enbVar.b = false;
        enbVar.a(i);
        enbVar.a(qm0Var.x);
        for (float f2 : pm0Var.b) {
            enbVar.c(f2);
        }
        enbVar.c(qm0Var.W);
        enbVar.c(qm0Var.X);
        enbVar.c(qm0Var.Y);
        long j = enbVar.b ? -1L : enbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = a4f.b(this.f, i, pm0Var.b, qm0Var.W, qm0Var.x, qm0Var.X, qm0Var.Y, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = pm0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(qm0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
