// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b24 extends FrameLayout {
    public final /* synthetic */ y44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b24(y44 y44Var, Context context) {
        super(context);
        this.a = y44Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y44 y44Var = this.a;
        e24 e24Var = y44Var.p0;
        if (view != y44Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, e24Var.getY() + e24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
