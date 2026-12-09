// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d24 extends FrameLayout {
    public final /* synthetic */ a54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d24(a54 a54Var, Context context) {
        super(context);
        this.a = a54Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a54 a54Var = this.a;
        g24 g24Var = a54Var.p0;
        if (view != a54Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, g24Var.getY() + g24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
