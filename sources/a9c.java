// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a9c extends rua {
    public final vn3 V;
    public final /* synthetic */ d9c W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9c(d9c d9cVar, Context context) {
        super(context);
        this.W = d9cVar;
        this.V = new vn3((byte) 8);
    }

    @Override // rua, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = gl.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), nr7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        vua.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = gl.P;
        rectF.set((getWidth() - M) - gl.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.s(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
