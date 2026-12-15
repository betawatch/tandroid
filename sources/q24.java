// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q24 extends FrameLayout {
    public final /* synthetic */ o54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q24(o54 o54Var, Context context) {
        super(context);
        this.a = o54Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o54 o54Var = this.a;
        t24 t24Var = o54Var.p0;
        if (view != o54Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, t24Var.getY() + t24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
