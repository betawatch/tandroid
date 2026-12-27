// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j74 extends FrameLayout {
    public final /* synthetic */ i94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j74(i94 i94Var, Context context) {
        super(context);
        this.a = i94Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i94 i94Var = this.a;
        o74 o74Var = i94Var.M;
        k64 k64Var = i94Var.c0;
        v74 v74Var = i94Var.T;
        if (view != v74Var && view != k64Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = o74Var.getY() + o74Var.getMeasuredHeight() + 1.0f;
        if (view == v74Var && k64Var != null) {
            y = Math.max(y, k64Var.getY() + k64Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (an.M(16.0f) * i94Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
