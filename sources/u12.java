// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u12 extends FrameLayout {
    private final Path a;
    public final lp3 b;

    public u12(Context context) {
        super(context);
        this.a = new Path();
        this.b = new lp3((byte) 8);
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
        canvas.saveLayerAlpha(rectF, uv7.d4, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), bm.M(6.0f) + getPaddingTop());
        lp3 lp3Var = this.b;
        lp3Var.q(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - bm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        lp3Var.q(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
