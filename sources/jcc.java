// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jcc extends dya {
    public final xo3 V;
    public final /* synthetic */ mcc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcc(mcc mccVar, Context context) {
        super(context);
        this.W = mccVar;
        this.V = new xo3((byte) 8);
    }

    @Override // dya, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = bm.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), dv7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        hya.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = bm.P;
        rectF.set((getWidth() - M) - bm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
