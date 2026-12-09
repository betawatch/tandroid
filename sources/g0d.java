// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class g0d extends FrameLayout {
    public final /* synthetic */ j0d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0d(j0d j0dVar, Context context) {
        super(context);
        this.a = j0dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        c3d c3dVar = this.a.j;
        c3dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (c3dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
