// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c24 extends FrameLayout {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ w44 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c24(w44 w44Var, Context context, boolean z) {
        super(context);
        this.b = w44Var;
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w44 w44Var = this.b;
        j24 j24Var = w44Var.C0;
        e24 e24Var = w44Var.E0;
        i24 i24Var = w44Var.H0;
        if (this.a || !(view == e24Var || view == i24Var)) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = j24Var.getY() + j24Var.getMeasuredHeight() + 1.0f;
        if (view == e24Var) {
            y = Math.max(y, i24Var.getY() + i24Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (ul.M(16.0f) * w44Var.a.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w44 w44Var = this.b;
        w44Var.L0 = true;
        w44Var.Z();
        p24 p24Var = w44Var.U0;
        if (p24Var != null) {
            p24Var.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w44 w44Var = this.b;
        w44Var.L0 = false;
        w44Var.Z();
        p24 p24Var = w44Var.U0;
        if (p24Var != null) {
            p24Var.a();
        }
    }
}
