// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class c12 extends FrameLayout {
    private final Path a;
    public final un3 b;

    public c12(Context context) {
        super(context);
        this.a = new Path();
        this.b = new un3((byte) 8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = gl.M(20.0f);
        RectF rectF = gl.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, or7.d4, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), gl.M(6.0f) + getPaddingTop());
        un3 un3Var = this.b;
        un3Var.s(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - gl.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        un3Var.s(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
