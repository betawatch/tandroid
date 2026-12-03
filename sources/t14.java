// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t14 extends FrameLayout {
    public final /* synthetic */ r44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t14(r44 r44Var, Context context) {
        super(context);
        this.a = r44Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r44 r44Var = this.a;
        w14 w14Var = r44Var.p0;
        if (view != r44Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, w14Var.getY() + w14Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
