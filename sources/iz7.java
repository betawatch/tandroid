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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class iz7 extends FrameLayout implements ptb {
    public static final rra J;
    public static final rra K;
    public static final rra L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final stb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final nva e;
    public float f;
    public final nva h;
    public float n;
    public final nva r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        rra rraVar = new rra(new rt7((byte) 4), new rt7((byte) 5));
        rraVar.c = 100.0f;
        J = rraVar;
        rra rraVar2 = new rra(new rt7((byte) 6), new rt7((byte) 7));
        rraVar2.c = 100.0f;
        K = rraVar2;
        rra rraVar3 = new rra(new rt7((byte) 8), new rt7((byte) 9));
        rraVar3.c = 100.0f;
        L = rraVar3;
    }

    public iz7(Context context, stb stbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new nva(this, J);
        this.h = new nva(this, K);
        this.r = new nva(this, L);
        float max = Math.max(2, pl.M(0.5f));
        this.w = max;
        this.x = pl.M(1.6667f);
        this.H = stbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(pl.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, pl.M(6.0f), 0, 0);
    }

    public static void d(nva nvaVar, float f) {
        float f2 = f * 100.0f;
        ova ovaVar = nvaVar.m;
        if (ovaVar == null || f2 != ((float) ovaVar.i)) {
            nvaVar.d();
            ova ovaVar2 = new ova(f2);
            ovaVar2.b(500.0f);
            ovaVar2.a(1.0f);
            ovaVar2.i = f2;
            nvaVar.m = ovaVar2;
            nvaVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // ptb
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
        stb stbVar = this.H;
        int f = mo2.f((!this.E || this.G) ? this.n : 0.0f, wtb.v0(i, stbVar), wtb.v0(wtb.I6, stbVar));
        int i2 = wtb.q7;
        this.d.setColor(mo2.f(this.s, f, wtb.v0(i2, stbVar)));
        setColor(mo2.f(this.s, mo2.f((!this.E || this.G) ? this.f : 0.0f, wtb.v0(wtb.k6, stbVar), wtb.v0(wtb.l6, stbVar)), wtb.v0(i2, stbVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = wtb.H6;
        stb stbVar = this.H;
        int f2 = mo2.f((!this.E || this.G) ? this.n : 0.0f, wtb.v0(i, stbVar), wtb.v0(wtb.I6, stbVar));
        int i2 = wtb.q7;
        int f3 = mo2.f(this.s, f2, wtb.v0(i2, stbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = mo2.f(this.s, mo2.f((!this.E || this.G) ? this.f : 0.0f, wtb.v0(wtb.k6, stbVar), wtb.v0(wtb.l6, stbVar)), wtb.v0(i2, stbVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - pl.M(1.75f));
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
        float z2 = z ? en4.z(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * z2;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(pl.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - pl.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, pl.M(8.0f), pl.M(8.0f), paint);
        canvas.restore();
        float M = pl.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M;
        canvas.drawLine(((((M + measureText) + pl.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - pl.M(6.0f), paddingTop2, paint);
        float M2 = f7 + pl.M(4.0f);
        canvas.drawLine(M, paddingTop2, ((M - M2) * (z ? this.n : 1.0f)) + M2, paddingTop2, paint);
        canvas.save();
        canvas.scale(z2, z2, pl.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, pl.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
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
            ve4.g(e, true);
        }
    }
}
