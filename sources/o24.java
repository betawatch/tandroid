// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o24 extends FrameLayout {
    public final Paint a;
    public final /* synthetic */ a54 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o24(a54 a54Var, Context context) {
        super(context);
        this.b = a54Var;
        this.a = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a54 a54Var = this.b;
        n24 n24Var = a54Var.C0;
        float M = bm.M(50.0f) * a54Var.u1.o();
        if (M > getMeasuredHeight()) {
            return;
        }
        canvas.save();
        if (M != 0.0f) {
            canvas.clipRect(0.0f, M, getMeasuredWidth(), getMeasuredHeight());
        }
        int y = a54Var.y(nwb.zf);
        Paint paint = this.a;
        paint.setColor(y);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), n24Var.getExpandedOffset() + bm.M(36.0f), paint);
        super.dispatchDraw(canvas);
        if (n24Var.s != null) {
            canvas.save();
            float f = n24Var.d0 - n24Var.e0;
            float f2 = n24Var.w;
            if (f2 > 0.0f) {
                f = ((n24Var.s.getX() - n24Var.getScrollX()) * n24Var.w) + ((1.0f - f2) * f);
            }
            canvas.translate(f, 0.0f);
            n24Var.s.draw(canvas);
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
