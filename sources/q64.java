// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q64 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ i94 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q64(i94 i94Var, Context context, boolean z) {
        super(context);
        this.b = i94Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i94 i94Var = this.b;
        w64 w64Var = i94Var.F0;
        s64 s64Var = i94Var.H0;
        v64 v64Var = i94Var.K0;
        if (this.a || !(view == s64Var || view == v64Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = w64Var.getY() + w64Var.getMeasuredHeight() + 1.0f;
        if (view == s64Var) {
            y = Math.max(y, v64Var.getY() + v64Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (an.M(16.0f) * i94Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i94 i94Var = this.b;
        i94Var.O0 = true;
        i94Var.Y();
        c74 c74Var = i94Var.X0;
        if (c74Var != null) {
            c74Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i94 i94Var = this.b;
        i94Var.O0 = false;
        i94Var.Y();
        c74 c74Var = i94Var.X0;
        if (c74Var != null) {
            c74Var.a();
        }
    }
}
