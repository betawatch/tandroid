// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class c9b extends View {
    public final String a;
    public final String b;
    public final q49 c;
    public final Paint d;
    public final TextPaint e;
    public final TextPaint f;
    public final RectF h;
    public float n;
    public final Rect r;

    public c9b(Context context, int i, String str, String str2) {
        super(context);
        this.r = new Rect();
        this.a = str;
        this.b = str2;
        q49 q49Var = new q49(i, hm.L(36.0f), hm.L(36.0f), true, null);
        this.c = q49Var;
        q49Var.F(1);
        q49Var.M(this);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setColor(383310040);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint.setTypeface(hm.o());
        TextPaint textPaint2 = new TextPaint(1);
        this.f = textPaint2;
        textPaint2.setColor(-1761607681);
        textPaint2.setTextSize(TypedValue.applyDimension(1, 14.0f, getResources().getDisplayMetrics()));
        this.h = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int L = hm.L(40.0f);
        int measuredHeight = getMeasuredHeight() / 2;
        int L2 = (int) ((hm.L(8.0f) * this.n) + hm.L(36.0f));
        int i = L2 / 2;
        int i2 = L - i;
        int i3 = measuredHeight - i;
        q49 q49Var = this.c;
        q49Var.setBounds(i2, i3, i2 + L2, L2 + i3);
        q49Var.draw(canvas);
        if (this.n > 0.0f) {
            float N = (1.0f - this.n) * hm.N(4.0f);
            float f = N * 2.0f;
            float measuredWidth = getMeasuredWidth() - f;
            float measuredHeight2 = getMeasuredHeight() - f;
            RectF rectF = this.h;
            rectF.set(N, N, measuredWidth, measuredHeight2);
            int i4 = (int) (this.n * 30.0f);
            Paint paint = this.d;
            paint.setAlpha(i4);
            canvas.drawRoundRect(rectF, hm.N(12.0f), hm.N(12.0f), paint);
            canvas.save();
            float f2 = this.n;
            canvas.scale((f2 * 0.05f) + 1.0f, (f2 * 0.05f) + 1.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        }
        canvas.drawText(this.a, hm.N(80.0f), (getMeasuredHeight() / 2.0f) - hm.N(4.0f), this.e);
        canvas.drawText(this.b, hm.N(80.0f), hm.N(18.0f) + (getMeasuredHeight() / 2.0f), this.f);
        if (this.n > 0.0f) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int L = hm.L(40.0f);
        int measuredHeight = getMeasuredHeight() / 2;
        int L2 = hm.L(36.0f);
        int i3 = L2 / 2;
        int i4 = L - i3;
        int i5 = measuredHeight - i3;
        this.c.setBounds(i4, i5, i4 + L2, L2 + i5);
    }
}
