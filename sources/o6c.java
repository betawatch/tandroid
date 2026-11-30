// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o6c extends fsa {
    public final zm3 V;
    public final /* synthetic */ r6c W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6c(r6c r6cVar, Context context) {
        super(context);
        this.W = r6cVar;
        this.V = new zm3((byte) 7);
    }

    @Override // fsa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = gl.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), ep7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        jsa.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = gl.P;
        rectF.set((getWidth() - M) - gl.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
