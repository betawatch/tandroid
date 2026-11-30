// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c04 extends FrameLayout {
    public final /* synthetic */ a34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c04(a34 a34Var, Context context) {
        super(context);
        this.a = a34Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a34 a34Var = this.a;
        f04 f04Var = a34Var.p0;
        if (view != a34Var.i0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, f04Var.getY() + f04Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
