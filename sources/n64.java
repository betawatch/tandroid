// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n64 extends FrameLayout {
    public final /* synthetic */ j94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n64(j94 j94Var, Context context) {
        super(context);
        this.a = j94Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j94 j94Var = this.a;
        q64 q64Var = j94Var.s0;
        if (view != j94Var.l0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, q64Var.getY() + q64Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
