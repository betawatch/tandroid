// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class k5d extends FrameLayout {
    public final /* synthetic */ n5d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5d(n5d n5dVar, Context context) {
        super(context);
        this.a = n5dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        g8d g8dVar = this.a.j;
        g8dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (g8dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
