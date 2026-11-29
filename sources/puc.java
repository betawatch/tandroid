// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class puc extends FrameLayout {
    public final /* synthetic */ suc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public puc(suc sucVar, Context context) {
        super(context);
        this.a = sucVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        lxc lxcVar = this.a.j;
        lxcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (lxcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
