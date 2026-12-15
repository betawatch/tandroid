// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class h5d extends FrameLayout {
    public final /* synthetic */ j5d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5d(j5d j5dVar, Context context) {
        super(context);
        this.a = j5dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        z4d z4dVar = this.a.j;
        z4dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (z4dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
