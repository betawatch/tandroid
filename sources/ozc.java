// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ozc extends FrameLayout {
    public final /* synthetic */ rzc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ozc(rzc rzcVar, Context context) {
        super(context);
        this.a = rzcVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        g2d g2dVar = this.a.j;
        g2dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (g2dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
