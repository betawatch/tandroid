// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class o3g extends FrameLayout {
    public final /* synthetic */ q3g a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3g(q3g q3gVar, Context context) {
        super(context);
        this.a = q3gVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        g3g g3gVar = this.a.j;
        g3gVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (g3gVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
