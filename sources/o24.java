// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class o24 extends FrameLayout {
    public final /* synthetic */ m54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o24(m54 m54Var, Context context) {
        super(context);
        this.a = m54Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m54 m54Var = this.a;
        r24 r24Var = m54Var.p0;
        if (view != m54Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, r24Var.getY() + r24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
