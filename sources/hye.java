// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hye extends FrameLayout {
    public final /* synthetic */ kye a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hye(kye kyeVar, Context context) {
        super(context);
        this.a = kyeVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        e1f e1fVar = this.a.j;
        e1fVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (e1fVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
