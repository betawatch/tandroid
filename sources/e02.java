// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e02 extends FrameLayout {
    private final Path a;
    public final qg2 b;
    public int c;
    public final /* synthetic */ f12 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e02(f12 f12Var, Context context) {
        super(context);
        this.d = f12Var;
        this.a = new Path();
        this.b = new qg2((byte) 21);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        f12 f12Var = this.d;
        zm0 zm0Var = f12Var.N1;
        if (zm0Var != null) {
            zm0Var.setBounds(0, (int) f12Var.c3, getMeasuredWidth(), getMeasuredHeight());
            zm0Var.draw(canvas);
        }
        float M = pm.M(20.0f);
        int M2 = pm.M(7.0f);
        int M3 = pm.M(7.0f);
        RectF rectF = pm.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, jq7.d4, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), pm.M(6.0f) + M2);
        qg2 qg2Var = this.b;
        qg2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - pm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        qg2Var.l(canvas, rectF, 3, 1.0f);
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
        imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(q33.h).start();
    }
}
