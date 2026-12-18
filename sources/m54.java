// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m54 extends FrameLayout {
    public final /* synthetic */ i84 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m54(i84 i84Var, Context context) {
        super(context);
        this.a = i84Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i84 i84Var = this.a;
        p54 p54Var = i84Var.s0;
        if (view != i84Var.l0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, p54Var.getY() + p54Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
