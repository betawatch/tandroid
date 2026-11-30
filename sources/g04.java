// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g04 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ a34 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g04(a34 a34Var, Context context, boolean z) {
        super(context);
        this.b = a34Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a34 a34Var = this.b;
        n04 n04Var = a34Var.C0;
        i04 i04Var = a34Var.E0;
        m04 m04Var = a34Var.H0;
        if (this.a || !(view == i04Var || view == m04Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = n04Var.getY() + n04Var.getMeasuredHeight() + 1.0f;
        if (view == i04Var) {
            y = Math.max(y, m04Var.getY() + m04Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (hl.M(16.0f) * a34Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a34 a34Var = this.b;
        a34Var.L0 = true;
        a34Var.Z();
        t04 t04Var = a34Var.U0;
        if (t04Var != null) {
            t04Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a34 a34Var = this.b;
        a34Var.L0 = false;
        a34Var.Z();
        t04 t04Var = a34Var.U0;
        if (t04Var != null) {
            t04Var.a();
        }
    }
}
