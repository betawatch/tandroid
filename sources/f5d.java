// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class f5d extends FrameLayout {
    public final /* synthetic */ h5d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5d(h5d h5dVar, Context context) {
        super(context);
        this.a = h5dVar;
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
