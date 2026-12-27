// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h8e extends x8b {
    public final t63 b0;
    public final /* synthetic */ k8e c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8e(k8e k8eVar, Context context) {
        super(context);
        this.c0 = k8eVar;
        this.b0 = new t63((byte) 13);
    }

    @Override // x8b, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = an.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), e38.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        b9b.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = an.P;
        rectF.set((getWidth() - M) - an.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
