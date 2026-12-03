// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class s24 extends FrameLayout {
    public final /* synthetic */ s44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s24(s44 s44Var, Context context) {
        super(context);
        this.a = s44Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s44 s44Var = this.a;
        x24 x24Var = s44Var.J;
        s14 s14Var = s44Var.W;
        f34 f34Var = s44Var.Q;
        if (view != f34Var && view != s14Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = x24Var.getY() + x24Var.getMeasuredHeight() + 1.0f;
        if (view == f34Var && s14Var != null) {
            y = Math.max(y, s14Var.getY() + s14Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (pl.M(16.0f) * s44Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
