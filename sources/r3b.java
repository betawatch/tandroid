// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r3b extends View {
    public final String a;
    public final String b;
    public final n39 c;
    public final Paint d;
    public final TextPaint e;
    public final TextPaint f;
    public final RectF h;
    public float n;
    public final Rect r;

    public r3b(Context context, int i, String str, String str2) {
        super(context);
        this.r = new Rect();
        this.a = str;
        this.b = str2;
        n39 n39Var = new n39(i, pm.M(36.0f), pm.M(36.0f), true, null);
        this.c = n39Var;
        n39Var.G(1);
        n39Var.N(this);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setColor(383310040);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint.setTypeface(pm.o());
        TextPaint textPaint2 = new TextPaint(1);
        this.f = textPaint2;
        textPaint2.setColor(-1761607681);
        textPaint2.setTextSize(TypedValue.applyDimension(1, 14.0f, getResources().getDisplayMetrics()));
        this.h = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int M = pm.M(40.0f);
        int measuredHeight = getMeasuredHeight() / 2;
        int M2 = (int) ((pm.M(8.0f) * this.n) + pm.M(36.0f));
        int i = M2 / 2;
        int i2 = M - i;
        int i3 = measuredHeight - i;
        n39 n39Var = this.c;
        n39Var.setBounds(i2, i3, i2 + M2, M2 + i3);
        n39Var.draw(canvas);
        if (this.n > 0.0f) {
            float O = (1.0f - this.n) * pm.O(4.0f);
            float f = O * 2.0f;
            float measuredWidth = getMeasuredWidth() - f;
            float measuredHeight2 = getMeasuredHeight() - f;
            RectF rectF = this.h;
            rectF.set(O, O, measuredWidth, measuredHeight2);
            int i4 = (int) (this.n * 30.0f);
            Paint paint = this.d;
            paint.setAlpha(i4);
            canvas.drawRoundRect(rectF, pm.O(12.0f), pm.O(12.0f), paint);
            canvas.save();
            float f2 = this.n;
            canvas.scale((f2 * 0.05f) + 1.0f, (f2 * 0.05f) + 1.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        }
        canvas.drawText(this.a, pm.O(80.0f), (getMeasuredHeight() / 2.0f) - pm.O(4.0f), this.e);
        canvas.drawText(this.b, pm.O(80.0f), pm.O(18.0f) + (getMeasuredHeight() / 2.0f), this.f);
        if (this.n > 0.0f) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int M = pm.M(40.0f);
        int measuredHeight = getMeasuredHeight() / 2;
        int M2 = pm.M(36.0f);
        int i3 = M2 / 2;
        int i4 = M - i3;
        int i5 = measuredHeight - i3;
        this.c.setBounds(i4, i5, i4 + M2, M2 + i5);
    }
}
