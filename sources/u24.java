// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class u24 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ n54 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u24(n54 n54Var, Context context, boolean z) {
        super(context);
        this.b = n54Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n54 n54Var = this.b;
        b34 b34Var = n54Var.C0;
        w24 w24Var = n54Var.E0;
        a34 a34Var = n54Var.H0;
        if (this.a || !(view == w24Var || view == a34Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = b34Var.getY() + b34Var.getMeasuredHeight() + 1.0f;
        if (view == w24Var) {
            y = Math.max(y, a34Var.getY() + a34Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (bm.M(16.0f) * n54Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        n54 n54Var = this.b;
        n54Var.L0 = true;
        n54Var.Y();
        h34 h34Var = n54Var.U0;
        if (h34Var != null) {
            h34Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n54 n54Var = this.b;
        n54Var.L0 = false;
        n54Var.Y();
        h34 h34Var = n54Var.U0;
        if (h34Var != null) {
            h34Var.a();
        }
    }
}
