// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class c14 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ w34 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(w34 w34Var, Context context, boolean z) {
        super(context);
        this.b = w34Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w34 w34Var = this.b;
        j14 j14Var = w34Var.C0;
        e14 e14Var = w34Var.E0;
        i14 i14Var = w34Var.H0;
        if (this.a || !(view == e14Var || view == i14Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = j14Var.getY() + j14Var.getMeasuredHeight() + 1.0f;
        if (view == e14Var) {
            y = Math.max(y, i14Var.getY() + i14Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (gl.M(16.0f) * w34Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w34 w34Var = this.b;
        w34Var.L0 = true;
        w34Var.Z();
        p14 p14Var = w34Var.U0;
        if (p14Var != null) {
            p14Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w34 w34Var = this.b;
        w34Var.L0 = false;
        w34Var.Z();
        p14 p14Var = w34Var.U0;
        if (p14Var != null) {
            p14Var.a();
        }
    }
}
