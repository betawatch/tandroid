// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u24 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ o54 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u24(o54 o54Var, Context context, boolean z) {
        super(context);
        this.b = o54Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o54 o54Var = this.b;
        b34 b34Var = o54Var.C0;
        w24 w24Var = o54Var.E0;
        a34 a34Var = o54Var.H0;
        if (this.a || !(view == w24Var || view == a34Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = b34Var.getY() + b34Var.getMeasuredHeight() + 1.0f;
        if (view == w24Var) {
            y = Math.max(y, a34Var.getY() + a34Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (bm.M(16.0f) * o54Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o54 o54Var = this.b;
        o54Var.L0 = true;
        o54Var.Z();
        h34 h34Var = o54Var.U0;
        if (h34Var != null) {
            h34Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o54 o54Var = this.b;
        o54Var.L0 = false;
        o54Var.Z();
        h34 h34Var = o54Var.U0;
        if (h34Var != null) {
            h34Var.a();
        }
    }
}
