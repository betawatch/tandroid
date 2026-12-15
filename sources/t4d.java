// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class t4d extends FrameLayout {
    public final /* synthetic */ v4d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4d(v4d v4dVar, Context context) {
        super(context);
        this.a = v4dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        l4d l4dVar = this.a.j;
        l4dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (l4dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
