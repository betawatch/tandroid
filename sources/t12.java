// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class t12 extends FrameLayout {
    private final Path a;
    public final oo3 b;
    public int c;
    public final /* synthetic */ x22 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t12(x22 x22Var, Context context) {
        super(context);
        this.d = x22Var;
        this.a = new Path();
        this.b = new oo3((byte) 8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        x22 x22Var = this.d;
        hm0 hm0Var = x22Var.K1;
        if (hm0Var != null) {
            hm0Var.setBounds(0, (int) x22Var.Z2, getMeasuredWidth(), getMeasuredHeight());
            hm0Var.draw(canvas);
        }
        float M = pl.M(20.0f);
        int M2 = pl.M(7.0f);
        int M3 = pl.M(7.0f);
        RectF rectF = pl.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, es7.d4, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), pl.M(6.0f) + M2);
        oo3 oo3Var = this.b;
        oo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - pl.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        oo3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.c;
        ImageView imageView = this.d.C0;
        int top = i5 - imageView.getTop();
        super.onLayout(z, i, i2, i3, i4);
        this.c = getHeight();
        if (imageView.getVisibility() != 0 || getHeight() - imageView.getTop() == top) {
            return;
        }
        imageView.setTranslationY(imageView.getTranslationY() + ((getHeight() - imageView.getTop()) - top));
        imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(k63.h).start();
    }
}
