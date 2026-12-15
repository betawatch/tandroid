// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r24 extends FrameLayout {
    public final /* synthetic */ p54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r24(p54 p54Var, Context context) {
        super(context);
        this.a = p54Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p54 p54Var = this.a;
        u24 u24Var = p54Var.p0;
        if (view != p54Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, u24Var.getY() + u24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
