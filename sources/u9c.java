// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u9c extends kva {
    public final no3 V;
    public final /* synthetic */ x9c W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9c(x9c x9cVar, Context context) {
        super(context);
        this.W = x9cVar;
        this.V = new no3((byte) 8);
    }

    @Override // kva, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = ol.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), ds7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        ova.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = ol.P;
        rectF.set((getWidth() - M) - ol.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
