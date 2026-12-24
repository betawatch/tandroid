// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class q24 extends FrameLayout {
    public final /* synthetic */ n54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q24(n54 n54Var, Context context) {
        super(context);
        this.a = n54Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n54 n54Var = this.a;
        t24 t24Var = n54Var.p0;
        if (view != n54Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, t24Var.getY() + t24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
