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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class f38 extends FrameLayout implements tie {
    public static final eua M;
    public static final eua N;
    public static final eua O;
    public boolean H;
    public boolean I;
    public boolean J;
    public final wie K;
    public float L;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final xxa e;
    public float f;
    public final xxa h;
    public float n;
    public final xxa r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        eua euaVar = new eua(new yl7((byte) 15), new yl7((byte) 16));
        euaVar.c = 100.0f;
        M = euaVar;
        eua euaVar2 = new eua(new yl7((byte) 17), new yl7((byte) 18));
        euaVar2.c = 100.0f;
        N = euaVar2;
        eua euaVar3 = new eua(new yl7((byte) 19), new yl7((byte) 20));
        euaVar3.c = 100.0f;
        O = euaVar3;
    }

    public f38(Context context, wie wieVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new xxa(this, M);
        this.h = new xxa(this, N);
        this.r = new xxa(this, O);
        float max = Math.max(2, nm.M(0.5f));
        this.w = max;
        this.x = nm.M(1.6667f);
        this.K = wieVar;
        setWillNotDraw(false);
        textPaint.setTextSize(nm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, nm.M(6.0f), 0, 0);
    }

    public static void d(xxa xxaVar, float f) {
        float f2 = f * 100.0f;
        yxa yxaVar = xxaVar.m;
        if (yxaVar == null || f2 != ((float) yxaVar.i)) {
            xxaVar.d();
            yxa yxaVar2 = new yxa(f2);
            yxaVar2.b(500.0f);
            yxaVar2.a(1.0f);
            yxaVar2.i = f2;
            xxaVar.m = yxaVar2;
            xxaVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.B6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.k7));
        hashSet.add(Integer.valueOf(aje.e6));
        hashSet.add(Integer.valueOf(aje.f6));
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
        int i = aje.B6;
        wie wieVar = this.K;
        int f = ro2.f((!this.H || this.J) ? this.n : 0.0f, aje.u0(i, wieVar), aje.u0(aje.C6, wieVar));
        int i2 = aje.k7;
        this.d.setColor(ro2.f(this.s, f, aje.u0(i2, wieVar)));
        setColor(ro2.f(this.s, ro2.f((!this.H || this.J) ? this.f : 0.0f, aje.u0(aje.e6, wieVar), aje.u0(aje.f6, wieVar)), aje.u0(i2, wieVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = aje.B6;
        wie wieVar = this.K;
        int f2 = ro2.f((!this.H || this.J) ? this.n : 0.0f, aje.u0(i, wieVar), aje.u0(aje.C6, wieVar));
        int i2 = aje.k7;
        int f3 = ro2.f(this.s, f2, aje.u0(i2, wieVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = ro2.f(this.s, ro2.f((!this.H || this.J) ? this.f : 0.0f, aje.u0(aje.e6, wieVar), aje.u0(aje.f6, wieVar)), aje.u0(i2, wieVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - nm.M(1.75f));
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
        float z2 = z ? rh4.z(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * z2;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(nm.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - nm.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), paint);
        canvas.restore();
        float M2 = nm.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M2;
        canvas.drawLine(((((M2 + measureText) + nm.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - nm.M(6.0f), paddingTop2, paint);
        float M3 = f7 + nm.M(4.0f);
        canvas.drawLine(M2, paddingTop2, ((M2 - M3) * (z ? this.n : 1.0f)) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(z2, z2, nm.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, nm.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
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
            tg4.g(e, true);
        }
    }
}
