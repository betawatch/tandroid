// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class qxc extends FrameLayout {
    public final /* synthetic */ txc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxc(txc txcVar, Context context) {
        super(context);
        this.a = txcVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        m0d m0dVar = this.a.j;
        m0dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (m0dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
