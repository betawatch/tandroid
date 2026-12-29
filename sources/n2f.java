// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n2f extends qza {
    public final cl2 b0;
    public final /* synthetic */ q2f c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2f(q2f q2fVar, Context context) {
        super(context);
        this.c0 = q2fVar;
        this.b0 = new cl2((byte) 17);
    }

    @Override // qza, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = nm.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), ex7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        uza.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = nm.P;
        rectF.set((getWidth() - M) - nm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
