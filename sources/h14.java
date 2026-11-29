// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h14 extends FrameLayout {
    public final Paint a;
    public final /* synthetic */ t34 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h14(t34 t34Var, Context context) {
        super(context);
        this.b = t34Var;
        this.a = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        t34 t34Var = this.b;
        g14 g14Var = t34Var.C0;
        float L = hm.L(50.0f) * t34Var.u1.o();
        if (L > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (L != 0.0f) {
            canvas.clipRect(0.0f, L, getMeasuredWidth(), getMeasuredHeight());
        }
        int x = t34Var.x(brb.zf);
        Paint paint = this.a;
        paint.setColor(x);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), g14Var.getExpandedOffset() + hm.L(36.0f), paint);
        super.dispatchDraw(canvas);
        if (g14Var.s != null) {
            canvas.save();
            float f = g14Var.d0 - g14Var.e0;
            float f2 = g14Var.w;
            if (f2 > 0.0f) {
                f = ((g14Var.s.getX() - g14Var.getScrollX()) * g14Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            g14Var.s.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b.Z();
    }
}
