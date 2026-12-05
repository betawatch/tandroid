// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class h2d extends FrameLayout {
    public final /* synthetic */ j2d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2d(j2d j2dVar, Context context) {
        super(context);
        this.a = j2dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        z1d z1dVar = this.a.j;
        z1dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (z1dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
