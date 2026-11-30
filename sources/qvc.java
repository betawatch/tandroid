// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class qvc extends FrameLayout {
    public final /* synthetic */ tvc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qvc(tvc tvcVar, Context context) {
        super(context);
        this.a = tvcVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        myc mycVar = this.a.j;
        mycVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (mycVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
