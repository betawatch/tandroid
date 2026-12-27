// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m64 extends FrameLayout {
    public final /* synthetic */ i94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m64(i94 i94Var, Context context) {
        super(context);
        this.a = i94Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i94 i94Var = this.a;
        p64 p64Var = i94Var.s0;
        if (view != i94Var.l0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, p64Var.getY() + p64Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
