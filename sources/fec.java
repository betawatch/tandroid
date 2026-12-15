// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fec extends lza {
    public final lp3 V;
    public final /* synthetic */ iec W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fec(iec iecVar, Context context) {
        super(context);
        this.W = iecVar;
        this.V = new lp3((byte) 8);
    }

    @Override // lza, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = bm.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), sv7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        pza.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = bm.P;
        rectF.set((getWidth() - M) - bm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.q(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
