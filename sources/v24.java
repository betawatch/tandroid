// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v24 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ p54 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v24(p54 p54Var, Context context, boolean z) {
        super(context);
        this.b = p54Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p54 p54Var = this.b;
        c34 c34Var = p54Var.C0;
        x24 x24Var = p54Var.E0;
        b34 b34Var = p54Var.H0;
        if (this.a || !(view == x24Var || view == b34Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = c34Var.getY() + c34Var.getMeasuredHeight() + 1.0f;
        if (view == x24Var) {
            y = Math.max(y, b34Var.getY() + b34Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (bm.M(16.0f) * p54Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p54 p54Var = this.b;
        p54Var.L0 = true;
        p54Var.Z();
        i34 i34Var = p54Var.U0;
        if (i34Var != null) {
            i34Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p54 p54Var = this.b;
        p54Var.L0 = false;
        p54Var.Z();
        i34 i34Var = p54Var.U0;
        if (i34Var != null) {
            i34Var.a();
        }
    }
}
