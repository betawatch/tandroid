// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class a3d extends FrameLayout {
    public final /* synthetic */ c3d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3d(c3d c3dVar, Context context) {
        super(context);
        this.a = c3dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        r2d r2dVar = this.a.j;
        r2dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (r2dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
