// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class s24 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ m54 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s24(m54 m54Var, Context context, boolean z) {
        super(context);
        this.b = m54Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m54 m54Var = this.b;
        z24 z24Var = m54Var.C0;
        u24 u24Var = m54Var.E0;
        y24 y24Var = m54Var.H0;
        if (this.a || !(view == u24Var || view == y24Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = z24Var.getY() + z24Var.getMeasuredHeight() + 1.0f;
        if (view == u24Var) {
            y = Math.max(y, y24Var.getY() + y24Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (bm.M(16.0f) * m54Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m54 m54Var = this.b;
        m54Var.L0 = true;
        m54Var.Z();
        f34 f34Var = m54Var.U0;
        if (f34Var != null) {
            f34Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m54 m54Var = this.b;
        m54Var.L0 = false;
        m54Var.Z();
        f34 f34Var = m54Var.U0;
        if (f34Var != null) {
            f34Var.a();
        }
    }
}
