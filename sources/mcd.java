// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class mcd extends FrameLayout {
    public final /* synthetic */ pcd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mcd(pcd pcdVar, Context context) {
        super(context);
        this.a = pcdVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        hfd hfdVar = this.a.j;
        hfdVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (hfdVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
