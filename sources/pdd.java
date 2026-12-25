// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class pdd extends FrameLayout {
    public final /* synthetic */ sdd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pdd(sdd sddVar, Context context) {
        super(context);
        this.a = sddVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        mgd mgdVar = this.a.j;
        mgdVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (mgdVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
