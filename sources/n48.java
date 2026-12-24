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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class n48 extends FrameLayout implements h0c {
    public static final uxa J;
    public static final uxa K;
    public static final uxa L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final k0c H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final l1b e;
    public float f;
    public final l1b h;
    public float n;
    public final l1b r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        uxa uxaVar = new uxa(new ut7((byte) 10), new ut7((byte) 11));
        uxaVar.c = 100.0f;
        J = uxaVar;
        uxa uxaVar2 = new uxa(new ut7((byte) 12), new ut7((byte) 13));
        uxaVar2.c = 100.0f;
        K = uxaVar2;
        uxa uxaVar3 = new uxa(new ut7((byte) 14), new ut7((byte) 15));
        uxaVar3.c = 100.0f;
        L = uxaVar3;
    }

    public n48(Context context, k0c k0cVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new l1b(this, J);
        this.h = new l1b(this, K);
        this.r = new l1b(this, L);
        float max = Math.max(2, bm.M(0.5f));
        this.w = max;
        this.x = bm.M(1.6667f);
        this.H = k0cVar;
        setWillNotDraw(false);
        textPaint.setTextSize(bm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, bm.M(6.0f), 0, 0);
    }

    public static void d(l1b l1bVar, float f) {
        float f2 = f * 100.0f;
        m1b m1bVar = l1bVar.m;
        if (m1bVar == null || f2 != ((float) m1bVar.i)) {
            l1bVar.d();
            m1b m1bVar2 = new m1b(f2);
            m1bVar2.b(500.0f);
            m1bVar2.a(1.0f);
            m1bVar2.i = f2;
            l1bVar.m = m1bVar2;
            l1bVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.B6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.k7));
        hashSet.add(Integer.valueOf(p0c.e6));
        hashSet.add(Integer.valueOf(p0c.f6));
    }

    public final void b(float f, float f2, boolean z) {
        if (z) {
            d(this.e, f);
            d(this.h, f2);
            return;
        }
        this.f = f;
        this.n = f2;
        if (!this.E) {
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
        int i = p0c.B6;
        k0c k0cVar = this.H;
        int f = fp2.f((!this.E || this.G) ? this.n : 0.0f, p0c.u0(i, k0cVar), p0c.u0(p0c.C6, k0cVar));
        int i2 = p0c.k7;
        this.d.setColor(fp2.f(this.s, f, p0c.u0(i2, k0cVar)));
        setColor(fp2.f(this.s, fp2.f((!this.E || this.G) ? this.f : 0.0f, p0c.u0(p0c.e6, k0cVar), p0c.u0(p0c.f6, k0cVar)), p0c.u0(i2, k0cVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = p0c.B6;
        k0c k0cVar = this.H;
        int f2 = fp2.f((!this.E || this.G) ? this.n : 0.0f, p0c.u0(i, k0cVar), p0c.u0(p0c.C6, k0cVar));
        int i2 = p0c.k7;
        int f3 = fp2.f(this.s, f2, p0c.u0(i2, k0cVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = fp2.f(this.s, fp2.f((!this.E || this.G) ? this.f : 0.0f, p0c.u0(p0c.e6, k0cVar), p0c.u0(p0c.f6, k0cVar)), p0c.u0(i2, k0cVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - bm.M(1.75f));
        float textSize = (textPaint.getTextSize() / 2.0f) + (getHeight() / 2.0f);
        EditTextBoldCursor editTextBoldCursor = this.y;
        boolean z = (editTextBoldCursor != null && editTextBoldCursor.length() == 0 && TextUtils.isEmpty(this.y.getHint())) || this.E || this.F;
        if (z) {
            float f5 = 1.0f - this.n;
            paddingTop += (textSize - paddingTop) * f5;
            f = f5 * this.I;
        } else {
            f = 0.0f;
        }
        float f6 = paddingTop;
        float strokeWidth = paint.getStrokeWidth();
        float z2 = z ? ho4.z(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * z2;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(bm.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - bm.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), paint);
        canvas.restore();
        float M = bm.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M;
        canvas.drawLine(((((M + measureText) + bm.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - bm.M(6.0f), paddingTop2, paint);
        float M2 = f7 + bm.M(4.0f);
        canvas.drawLine(M, paddingTop2, ((M - M2) * (z ? this.n : 1.0f)) + M2, paddingTop2, paint);
        canvas.save();
        canvas.scale(z2, z2, bm.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, bm.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
        canvas.restore();
    }

    public void setForceForceUseCenter(boolean z) {
        this.E = z;
        this.G = z;
        invalidate();
    }

    public void setForceUseCenter(boolean z) {
        this.E = z;
        invalidate();
    }

    public void setForceUseCenter2(boolean z) {
        this.F = z;
    }

    public void setLeftPadding(float f) {
        this.I = f;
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
            zf4.g(e, true);
        }
    }
}
