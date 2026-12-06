// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pbc extends hxa {
    public final uo3 V;
    public final /* synthetic */ sbc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbc(sbc sbcVar, Context context) {
        super(context);
        this.W = sbcVar;
        this.V = new uo3((byte) 8);
    }

    @Override // hxa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = ul.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), yt7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        lxa.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = ul.P;
        rectF.set((getWidth() - M) - ul.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
