// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o32 extends FrameLayout {
    private final Path a;
    public final s63 b;
    public int c;
    public final /* synthetic */ s42 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o32(s42 s42Var, Context context) {
        super(context);
        this.d = s42Var;
        this.a = new Path();
        this.b = new s63((byte) 13);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        s42 s42Var = this.d;
        eo0 eo0Var = s42Var.N1;
        if (eo0Var != null) {
            eo0Var.setBounds(0, (int) s42Var.c3, getMeasuredWidth(), getMeasuredHeight());
            eo0Var.draw(canvas);
        }
        float M = an.M(20.0f);
        int M2 = an.M(7.0f);
        int M3 = an.M(7.0f);
        RectF rectF = an.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, q28.d4, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), an.M(6.0f) + M2);
        s63 s63Var = this.b;
        s63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - an.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        s63Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.c;
        ImageView imageView = this.d.F0;
        int top = i5 - imageView.getTop();
        super.onLayout(z, i, i2, i3, i4);
        this.c = getHeight();
        if (imageView.getVisibility() != 0 || getHeight() - imageView.getTop() == top) {
            return;
        }
        imageView.setTranslationY(imageView.getTranslationY() + ((getHeight() - imageView.getTop()) - top));
        imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(c93.h).start();
    }
}
