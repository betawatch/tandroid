// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class unc extends f8b {
    public final z63 b0;
    public final /* synthetic */ xnc c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public unc(xnc xncVar, Context context) {
        super(context);
        this.c0 = xncVar;
        this.b0 = new z63((byte) 13);
    }

    @Override // f8b, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = cn.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), v28.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        j8b.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = cn.P;
        rectF.set((getWidth() - M) - cn.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
