// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i34 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t54 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i34(t54 t54Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = t54Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        byte b = this.a;
        t54 t54Var = this.b;
        switch (b) {
            case 0:
                h34 h34Var = t54Var.s0;
                if (view != t54Var.l0) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.clipRect(0.0f, h34Var.getY() + h34Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            default:
                a44 a44Var = t54Var.M;
                h34 h34Var2 = t54Var.c0;
                h44 h44Var = t54Var.T;
                if (view != h44Var && view != h34Var2) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                float y = a44Var.getY() + a44Var.getMeasuredHeight() + 1.0f;
                if (view == h44Var && h34Var2 != null) {
                    y = Math.max(y, h34Var2.getY() + h34Var2.getMeasuredHeight() + 1.0f);
                }
                canvas.clipRect(0.0f, y - (nm.M(16.0f) * t54Var.b.e), getMeasuredWidth(), getMeasuredHeight());
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
        }
    }
}
