// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class tof extends FrameLayout {
    public final /* synthetic */ wof a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tof(wof wofVar, Context context) {
        super(context);
        this.a = wofVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        prf prfVar = this.a.j;
        prfVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (prfVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
