// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class b2d extends FrameLayout {
    public final /* synthetic */ e2d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2d(e2d e2dVar, Context context) {
        super(context);
        this.a = e2dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        x4d x4dVar = this.a.j;
        x4dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (x4dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
