// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class pxc extends FrameLayout {
    public final /* synthetic */ sxc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pxc(sxc sxcVar, Context context) {
        super(context);
        this.a = sxcVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        l0d l0dVar = this.a.j;
        l0dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (l0dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
