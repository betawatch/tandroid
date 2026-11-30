// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q02 extends FrameLayout {
    private final Path a;
    public final cn3 b;

    public q02(Context context) {
        super(context);
        this.a = new Path();
        this.b = new cn3((byte) 8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = hl.M(20.0f);
        RectF rectF = hl.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, lq7.d4, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), hl.M(6.0f) + getPaddingTop());
        cn3 cn3Var = this.b;
        cn3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - hl.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        cn3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
