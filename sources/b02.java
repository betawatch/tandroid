// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b02 extends FrameLayout {
    private final Path a;
    public final qg2 b;

    public b02(Context context) {
        super(context);
        this.a = new Path();
        this.b = new qg2((byte) 21);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = pm.M(20.0f);
        RectF rectF = pm.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, jq7.d4, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), pm.M(6.0f) + getPaddingTop());
        qg2 qg2Var = this.b;
        qg2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - pm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        qg2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
