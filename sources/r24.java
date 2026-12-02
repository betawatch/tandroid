// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class r24 extends FrameLayout {
    public final /* synthetic */ r44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r24(r44 r44Var, Context context) {
        super(context);
        this.a = r44Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r44 r44Var = this.a;
        w24 w24Var = r44Var.J;
        r14 r14Var = r44Var.W;
        e34 e34Var = r44Var.Q;
        if (view != e34Var && view != r14Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = w24Var.getY() + w24Var.getMeasuredHeight() + 1.0f;
        if (view == e34Var && r14Var != null) {
            y = Math.max(y, r14Var.getY() + r14Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (ol.M(16.0f) * r44Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
