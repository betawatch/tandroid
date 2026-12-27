// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class swe extends FrameLayout {
    public final /* synthetic */ vwe a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public swe(vwe vweVar, Context context) {
        super(context);
        this.a = vweVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        pze pzeVar = this.a.j;
        pzeVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (pzeVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
