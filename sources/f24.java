// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f24 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ y44 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f24(y44 y44Var, Context context, boolean z) {
        super(context);
        this.b = y44Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y44 y44Var = this.b;
        l24 l24Var = y44Var.C0;
        h24 h24Var = y44Var.E0;
        k24 k24Var = y44Var.H0;
        if (this.a || !(view == h24Var || view == k24Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = l24Var.getY() + l24Var.getMeasuredHeight() + 1.0f;
        if (view == h24Var) {
            y = Math.max(y, k24Var.getY() + k24Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (am.M(16.0f) * y44Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y44 y44Var = this.b;
        y44Var.L0 = true;
        y44Var.Z();
        r24 r24Var = y44Var.U0;
        if (r24Var != null) {
            r24Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y44 y44Var = this.b;
        y44Var.L0 = false;
        y44Var.Z();
        r24 r24Var = y44Var.U0;
        if (r24Var != null) {
            r24Var.a();
        }
    }
}
