// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t64 extends FrameLayout {
    public final /* synthetic */ p94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t64(p94 p94Var, Context context) {
        super(context);
        this.a = p94Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        p94 p94Var = this.a;
        w64 w64Var = p94Var.s0;
        if (view != p94Var.l0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, w64Var.getY() + w64Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
