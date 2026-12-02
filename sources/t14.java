// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class t14 extends FrameLayout {
    public final /* synthetic */ r44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t14(r44 r44Var, Context context) {
        super(context);
        this.a = r44Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r44 r44Var = this.a;
        w14 w14Var = r44Var.p0;
        if (view != r44Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, w14Var.getY() + w14Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
