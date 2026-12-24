// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cpc extends e9b {
    public final b73 b0;
    public final /* synthetic */ fpc c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpc(fpc fpcVar, Context context) {
        super(context);
        this.c0 = fpcVar;
        this.b0 = new b73((byte) 13);
    }

    @Override // e9b, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = cn.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), j38.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        i9b.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = cn.P;
        rectF.set((getWidth() - M) - cn.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
