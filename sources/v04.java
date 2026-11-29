// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v04 extends FrameLayout {
    public final /* synthetic */ t34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v04(t34 t34Var, Context context) {
        super(context);
        this.a = t34Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t34 t34Var = this.a;
        y04 y04Var = t34Var.p0;
        if (view != t34Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, y04Var.getY() + y04Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
