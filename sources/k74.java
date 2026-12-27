// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k74 extends FrameLayout {
    public final /* synthetic */ j94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k74(j94 j94Var, Context context) {
        super(context);
        this.a = j94Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j94 j94Var = this.a;
        p74 p74Var = j94Var.M;
        l64 l64Var = j94Var.c0;
        w74 w74Var = j94Var.T;
        if (view != w74Var && view != l64Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = p74Var.getY() + p74Var.getMeasuredHeight() + 1.0f;
        if (view == w74Var && l64Var != null) {
            y = Math.max(y, l64Var.getY() + l64Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (an.M(16.0f) * j94Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
