// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jbc extends ywa {
    public final oo3 V;
    public final /* synthetic */ mbc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbc(mbc mbcVar, Context context) {
        super(context);
        this.W = mbcVar;
        this.V = new oo3((byte) 8);
    }

    @Override // ywa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = pl.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), rt7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        cxa.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = pl.P;
        rectF.set((getWidth() - M) - pl.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
