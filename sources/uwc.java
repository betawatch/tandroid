// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class uwc extends FrameLayout {
    public final /* synthetic */ xwc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwc(xwc xwcVar, Context context) {
        super(context);
        this.a = xwcVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        rzc rzcVar = this.a.j;
        rzcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (rzcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
