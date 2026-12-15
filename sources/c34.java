// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c34 extends FrameLayout {
    public final Paint a;
    public final /* synthetic */ o54 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c34(o54 o54Var, Context context) {
        super(context);
        this.b = o54Var;
        this.a = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        o54 o54Var = this.b;
        b34 b34Var = o54Var.C0;
        float M = bm.M(50.0f) * o54Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = o54Var.y(cyb.tf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), b34Var.getExpandedOffset() + bm.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (b34Var.s != null) {
            canvas.save();
            float f = b34Var.d0 - b34Var.e0;
            float f2 = b34Var.w;
            if (f2 > 0.0f) {
                f = ((b34Var.s.getX() - b34Var.getScrollX()) * b34Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            b34Var.s.draw(canvas);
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
