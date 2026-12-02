// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class c9c extends sua {
    public final un3 V;
    public final /* synthetic */ f9c W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9c(f9c f9cVar, Context context) {
        super(context);
        this.W = f9cVar;
        this.V = new un3((byte) 8);
    }

    @Override // sua, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = gl.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), or7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        wua.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = gl.P;
        rectF.set((getWidth() - M) - gl.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.s(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
