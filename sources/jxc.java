// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class jxc extends FrameLayout {
    public final /* synthetic */ lxc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jxc(lxc lxcVar, Context context) {
        super(context);
        this.a = lxcVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        bxc bxcVar = this.a.j;
        bxcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (bxcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
