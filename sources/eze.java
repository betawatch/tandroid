// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eze extends vxa {
    public final bl2 b0;
    public final /* synthetic */ hze c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eze(hze hzeVar, Context context) {
        super(context);
        this.c0 = hzeVar;
        this.b0 = new bl2((byte) 17);
    }

    @Override // vxa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = nm.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), yv7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        zxa.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = nm.P;
        rectF.set((getWidth() - M) - nm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
