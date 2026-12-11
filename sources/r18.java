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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class r18 extends FrameLayout implements bwb {
    public static final hua J;
    public static final hua K;
    public static final hua L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final ewb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final zxa e;
    public float f;
    public final zxa h;
    public float n;
    public final zxa r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        hua huaVar = new hua(new mt7((byte) 9), new mt7((byte) 10));
        huaVar.c = 100.0f;
        J = huaVar;
        hua huaVar2 = new hua(new mt7((byte) 11), new mt7((byte) 12));
        huaVar2.c = 100.0f;
        K = huaVar2;
        hua huaVar3 = new hua(new mt7((byte) 13), new mt7((byte) 14));
        huaVar3.c = 100.0f;
        L = huaVar3;
    }

    public r18(Context context, ewb ewbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new zxa(this, J);
        this.h = new zxa(this, K);
        this.r = new zxa(this, L);
        float max = Math.max(2, am.M(0.5f));
        this.w = max;
        this.x = am.M(1.6667f);
        this.H = ewbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(am.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, am.M(6.0f), 0, 0);
    }

    public static void d(zxa zxaVar, float f) {
        float f2 = f * 100.0f;
        aya ayaVar = zxaVar.m;
        if (ayaVar == null || f2 != ((float) ayaVar.i)) {
            zxaVar.d();
            aya ayaVar2 = new aya(f2);
            ayaVar2.b(500.0f);
            ayaVar2.a(1.0f);
            ayaVar2.i = f2;
            zxaVar.m = ayaVar2;
            zxaVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.H6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.q7));
        hashSet.add(Integer.valueOf(jwb.k6));
        hashSet.add(Integer.valueOf(jwb.l6));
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
        int i = jwb.H6;
        ewb ewbVar = this.H;
        int f = vo2.f((!this.E || this.G) ? this.n : 0.0f, jwb.w0(i, ewbVar), jwb.w0(jwb.I6, ewbVar));
        int i2 = jwb.q7;
        this.d.setColor(vo2.f(this.s, f, jwb.w0(i2, ewbVar)));
        setColor(vo2.f(this.s, vo2.f((!this.E || this.G) ? this.f : 0.0f, jwb.w0(jwb.k6, ewbVar), jwb.w0(jwb.l6, ewbVar)), jwb.w0(i2, ewbVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = jwb.H6;
        ewb ewbVar = this.H;
        int f2 = vo2.f((!this.E || this.G) ? this.n : 0.0f, jwb.w0(i, ewbVar), jwb.w0(jwb.I6, ewbVar));
        int i2 = jwb.q7;
        int f3 = vo2.f(this.s, f2, jwb.w0(i2, ewbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = vo2.f(this.s, vo2.f((!this.E || this.G) ? this.f : 0.0f, jwb.w0(jwb.k6, ewbVar), jwb.w0(jwb.l6, ewbVar)), jwb.w0(i2, ewbVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - am.M(1.75f));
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
        float A = z ? ah4.A(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * A;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(am.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - am.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, am.M(8.0f), am.M(8.0f), paint);
        canvas.restore();
        float M = am.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M;
        canvas.drawLine(((((M + measureText) + am.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - am.M(6.0f), paddingTop2, paint);
        float M2 = f7 + am.M(4.0f);
        canvas.drawLine(M, paddingTop2, ((M - M2) * (z ? this.n : 1.0f)) + M2, paddingTop2, paint);
        canvas.save();
        canvas.scale(A, A, am.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, am.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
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
            lf4.g(e, true);
        }
    }
}
