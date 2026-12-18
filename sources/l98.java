// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Region;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class l98 extends FrameLayout implements c6c {
    public static final q3b M;
    public static final q3b N;
    public static final q3b O;
    public boolean H;
    public boolean I;
    public boolean J;
    public final f6c K;
    public float L;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final j7b e;
    public float f;
    public final j7b h;
    public float n;
    public final j7b r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        q3b q3bVar = new q3b(new tr7((byte) 15), new tr7((byte) 16));
        q3bVar.c = 100.0f;
        M = q3bVar;
        q3b q3bVar2 = new q3b(new tr7((byte) 17), new tr7((byte) 18));
        q3bVar2.c = 100.0f;
        N = q3bVar2;
        q3b q3bVar3 = new q3b(new tr7((byte) 19), new tr7((byte) 20));
        q3bVar3.c = 100.0f;
        O = q3bVar3;
    }

    public l98(Context context, f6c f6cVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new j7b(this, M);
        this.h = new j7b(this, N);
        this.r = new j7b(this, O);
        float max = Math.max(2, cm.M(0.5f));
        this.w = max;
        this.x = cm.M(1.6667f);
        this.K = f6cVar;
        setWillNotDraw(false);
        textPaint.setTextSize(cm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, cm.M(6.0f), 0, 0);
    }

    public static void d(j7b j7bVar, float f) {
        float f2 = f * 100.0f;
        k7b k7bVar = j7bVar.m;
        if (k7bVar == null || f2 != ((float) k7bVar.i)) {
            j7bVar.d();
            k7b k7bVar2 = new k7b(f2);
            k7bVar2.b(500.0f);
            k7bVar2.a(1.0f);
            k7bVar2.i = f2;
            j7bVar.m = k7bVar2;
            j7bVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.B6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.k7));
        hashSet.add(Integer.valueOf(j6c.e6));
        hashSet.add(Integer.valueOf(j6c.f6));
    }

    public final void b(float f, float f2, boolean z) {
        if (z) {
            d(this.e, f);
            d(this.h, f2);
            return;
        }
        this.f = f;
        this.n = f2;
        if (!this.H) {
            float f3 = this.x;
            float f4 = this.w;
            this.c.setStrokeWidth(((f3 - f4) * f) + f4);
        }
        f();
    }

    public final void c(boolean z, boolean z2) {
        b(z ? 1.0f : 0.0f, z2 ? 1.0f : 0.0f, true);
    }

    public final void e(EditTextBoldCursor editTextBoldCursor) {
        this.y = editTextBoldCursor;
        invalidate();
    }

    public final void f() {
        int i = j6c.B6;
        f6c f6cVar = this.K;
        int f = lq2.f((!this.H || this.J) ? this.n : 0.0f, j6c.u0(i, f6cVar), j6c.u0(j6c.C6, f6cVar));
        int i2 = j6c.k7;
        this.d.setColor(lq2.f(this.s, f, j6c.u0(i2, f6cVar)));
        setColor(lq2.f(this.s, lq2.f((!this.H || this.J) ? this.f : 0.0f, j6c.u0(j6c.e6, f6cVar), j6c.u0(j6c.f6, f6cVar)), j6c.u0(i2, f6cVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = j6c.B6;
        f6c f6cVar = this.K;
        int f2 = lq2.f((!this.H || this.J) ? this.n : 0.0f, j6c.u0(i, f6cVar), j6c.u0(j6c.C6, f6cVar));
        int i2 = j6c.k7;
        int f3 = lq2.f(this.s, f2, j6c.u0(i2, f6cVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = lq2.f(this.s, lq2.f((!this.H || this.J) ? this.f : 0.0f, j6c.u0(j6c.e6, f6cVar), j6c.u0(j6c.f6, f6cVar)), j6c.u0(i2, f6cVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - cm.M(1.75f));
        float textSize = (textPaint.getTextSize() / 2.0f) + (getHeight() / 2.0f);
        EditTextBoldCursor editTextBoldCursor = this.y;
        boolean z = (editTextBoldCursor != null && editTextBoldCursor.length() == 0 && TextUtils.isEmpty(this.y.getHint())) || this.H || this.I;
        if (z) {
            float f5 = 1.0f - this.n;
            paddingTop += (textSize - paddingTop) * f5;
            f = f5 * this.L;
        } else {
            f = 0.0f;
        }
        float f6 = paddingTop;
        float strokeWidth = paint.getStrokeWidth();
        float z2 = z ? nk4.z(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * z2;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(cm.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - cm.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint);
        canvas.restore();
        float M2 = cm.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M2;
        canvas.drawLine(((((M2 + measureText) + cm.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - cm.M(6.0f), paddingTop2, paint);
        float M3 = f7 + cm.M(4.0f);
        canvas.drawLine(M2, paddingTop2, ((M2 - M3) * (z ? this.n : 1.0f)) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(z2, z2, cm.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, cm.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
        canvas.restore();
    }

    public void setForceForceUseCenter(boolean z) {
        this.H = z;
        this.J = z;
        invalidate();
    }

    public void setForceUseCenter(boolean z) {
        this.H = z;
        invalidate();
    }

    public void setForceUseCenter2(boolean z) {
        this.I = z;
    }

    public void setLeftPadding(float f) {
        this.L = f;
        invalidate();
    }

    public void setText(String str) {
        this.b = str;
        invalidate();
    }

    public void updateColors() {
        try {
            f();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
