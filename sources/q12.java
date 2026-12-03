// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class q12 extends FrameLayout {
    private final Path a;
    public final oo3 b;

    public q12(Context context) {
        super(context);
        this.a = new Path();
        this.b = new oo3((byte) 8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = pl.M(20.0f);
        RectF rectF = pl.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, es7.d4, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), pl.M(6.0f) + getPaddingTop());
        oo3 oo3Var = this.b;
        oo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - pl.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        oo3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
