// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class r64 extends FrameLayout {
    public final /* synthetic */ n94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r64(n94 n94Var, Context context) {
        super(context);
        this.a = n94Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n94 n94Var = this.a;
        u64 u64Var = n94Var.s0;
        if (view != n94Var.l0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, u64Var.getY() + u64Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
