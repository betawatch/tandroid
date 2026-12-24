// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class n12 extends FrameLayout {
    private final Path a;
    public final ue3 b;

    public n12(Context context) {
        super(context);
        this.a = new Path();
        this.b = new ue3((byte) 9);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = bm.M(20.0f);
        RectF rectF = bm.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, xw7.d4, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), bm.M(6.0f) + getPaddingTop());
        ue3 ue3Var = this.b;
        ue3Var.q(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - bm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        ue3Var.q(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
