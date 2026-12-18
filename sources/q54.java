// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q54 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ i84 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q54(i84 i84Var, Context context, boolean z) {
        super(context);
        this.b = i84Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i84 i84Var = this.b;
        w54 w54Var = i84Var.F0;
        s54 s54Var = i84Var.H0;
        v54 v54Var = i84Var.K0;
        if (this.a || !(view == s54Var || view == v54Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = w54Var.getY() + w54Var.getMeasuredHeight() + 1.0f;
        if (view == s54Var) {
            y = Math.max(y, v54Var.getY() + v54Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (cm.M(16.0f) * i84Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i84 i84Var = this.b;
        i84Var.O0 = true;
        i84Var.Y();
        c64 c64Var = i84Var.X0;
        if (c64Var != null) {
            c64Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i84 i84Var = this.b;
        i84Var.O0 = false;
        i84Var.Y();
        c64 c64Var = i84Var.X0;
        if (c64Var != null) {
            c64Var.a();
        }
    }
}
