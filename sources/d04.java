// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d04 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ x24 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d04(x24 x24Var, Context context, boolean z) {
        super(context);
        this.b = x24Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x24 x24Var = this.b;
        k04 k04Var = x24Var.C0;
        f04 f04Var = x24Var.E0;
        j04 j04Var = x24Var.H0;
        if (this.a || !(view == f04Var || view == j04Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = k04Var.getY() + k04Var.getMeasuredHeight() + 1.0f;
        if (view == f04Var) {
            y = Math.max(y, j04Var.getY() + j04Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (gl.M(16.0f) * x24Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        x24 x24Var = this.b;
        x24Var.L0 = true;
        x24Var.Y();
        q04 q04Var = x24Var.U0;
        if (q04Var != null) {
            q04Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x24 x24Var = this.b;
        x24Var.L0 = false;
        x24Var.Y();
        q04 q04Var = x24Var.U0;
        if (q04Var != null) {
            q04Var.a();
        }
    }
}
