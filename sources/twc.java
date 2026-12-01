// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class twc extends FrameLayout {
    public final /* synthetic */ wwc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public twc(wwc wwcVar, Context context) {
        super(context);
        this.a = wwcVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        pzc pzcVar = this.a.j;
        pzcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (pzcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
