// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u14 extends FrameLayout {
    public final /* synthetic */ s44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u14(s44 s44Var, Context context) {
        super(context);
        this.a = s44Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s44 s44Var = this.a;
        x14 x14Var = s44Var.p0;
        if (view != s44Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, x14Var.getY() + x14Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
