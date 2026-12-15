// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u12 extends FrameLayout {
    private final Path a;
    public final jp3 b;

    public u12(Context context) {
        super(context);
        this.a = new Path();
        this.b = new jp3((byte) 8);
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
        canvas.saveLayerAlpha(rectF, ov7.d4, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), bm.M(6.0f) + getPaddingTop());
        jp3 jp3Var = this.b;
        jp3Var.q(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - bm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        jp3Var.q(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
