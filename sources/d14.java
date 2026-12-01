// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d14 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ x34 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d14(x34 x34Var, Context context, boolean z) {
        super(context);
        this.b = x34Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x34 x34Var = this.b;
        k14 k14Var = x34Var.C0;
        f14 f14Var = x34Var.E0;
        j14 j14Var = x34Var.H0;
        if (this.a || !(view == f14Var || view == j14Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = k14Var.getY() + k14Var.getMeasuredHeight() + 1.0f;
        if (view == f14Var) {
            y = Math.max(y, j14Var.getY() + j14Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (gl.M(16.0f) * x34Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        x34 x34Var = this.b;
        x34Var.L0 = true;
        x34Var.Z();
        q14 q14Var = x34Var.U0;
        if (q14Var != null) {
            q14Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x34 x34Var = this.b;
        x34Var.L0 = false;
        x34Var.Z();
        q14 q14Var = x34Var.U0;
        if (q14Var != null) {
            q14Var.a();
        }
    }
}
