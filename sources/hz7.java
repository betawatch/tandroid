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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class hz7 extends FrameLayout implements otb {
    public static final qra J;
    public static final qra K;
    public static final qra L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final rtb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final mva e;
    public float f;
    public final mva h;
    public float n;
    public final mva r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        qra qraVar = new qra(new qt7((byte) 4), new qt7((byte) 5));
        qraVar.c = 100.0f;
        J = qraVar;
        qra qraVar2 = new qra(new qt7((byte) 6), new qt7((byte) 7));
        qraVar2.c = 100.0f;
        K = qraVar2;
        qra qraVar3 = new qra(new qt7((byte) 8), new qt7((byte) 9));
        qraVar3.c = 100.0f;
        L = qraVar3;
    }

    public hz7(Context context, rtb rtbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new mva(this, J);
        this.h = new mva(this, K);
        this.r = new mva(this, L);
        float max = Math.max(2, ol.M(0.5f));
        this.w = max;
        this.x = ol.M(1.6667f);
        this.H = rtbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(ol.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, ol.M(6.0f), 0, 0);
    }

    public static void d(mva mvaVar, float f) {
        float f2 = f * 100.0f;
        nva nvaVar = mvaVar.m;
        if (nvaVar == null || f2 != ((float) nvaVar.i)) {
            mvaVar.d();
            nva nvaVar2 = new nva(f2);
            nvaVar2.b(500.0f);
            nvaVar2.a(1.0f);
            nvaVar2.i = f2;
            mvaVar.m = nvaVar2;
            mvaVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.H6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.q7));
        hashSet.add(Integer.valueOf(wtb.k6));
        hashSet.add(Integer.valueOf(wtb.l6));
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
        int i = wtb.H6;
        rtb rtbVar = this.H;
        int f = lo2.f((!this.E || this.G) ? this.n : 0.0f, wtb.v0(i, rtbVar), wtb.v0(wtb.I6, rtbVar));
        int i2 = wtb.q7;
        this.d.setColor(lo2.f(this.s, f, wtb.v0(i2, rtbVar)));
        setColor(lo2.f(this.s, lo2.f((!this.E || this.G) ? this.f : 0.0f, wtb.v0(wtb.k6, rtbVar), wtb.v0(wtb.l6, rtbVar)), wtb.v0(i2, rtbVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = wtb.H6;
        rtb rtbVar = this.H;
        int f2 = lo2.f((!this.E || this.G) ? this.n : 0.0f, wtb.v0(i, rtbVar), wtb.v0(wtb.I6, rtbVar));
        int i2 = wtb.q7;
        int f3 = lo2.f(this.s, f2, wtb.v0(i2, rtbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = lo2.f(this.s, lo2.f((!this.E || this.G) ? this.f : 0.0f, wtb.v0(wtb.k6, rtbVar), wtb.v0(wtb.l6, rtbVar)), wtb.v0(i2, rtbVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - ol.M(1.75f));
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
        float A = z ? ig4.A(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * A;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(ol.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - ol.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), paint);
        canvas.restore();
        float M = ol.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M;
        canvas.drawLine(((((M + measureText) + ol.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - ol.M(6.0f), paddingTop2, paint);
        float M2 = f7 + ol.M(4.0f);
        canvas.drawLine(M, paddingTop2, ((M - M2) * (z ? this.n : 1.0f)) + M2, paddingTop2, paint);
        canvas.save();
        canvas.scale(A, A, ol.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, ol.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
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
            ue4.g(e, true);
        }
    }
}
