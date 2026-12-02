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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class sy7 extends FrameLayout implements xsb {
    public static final bra J;
    public static final bra K;
    public static final bra L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final atb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final uua e;
    public float f;
    public final uua h;
    public float n;
    public final uua r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        bra braVar = new bra(new bt7((byte) 5), new bt7((byte) 6));
        braVar.c = 100.0f;
        J = braVar;
        bra braVar2 = new bra(new bt7((byte) 7), new bt7((byte) 8));
        braVar2.c = 100.0f;
        K = braVar2;
        bra braVar3 = new bra(new bt7((byte) 9), new bt7((byte) 10));
        braVar3.c = 100.0f;
        L = braVar3;
    }

    public sy7(Context context, atb atbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new uua(this, J);
        this.h = new uua(this, K);
        this.r = new uua(this, L);
        float max = Math.max(2, gl.M(0.5f));
        this.w = max;
        this.x = gl.M(1.6667f);
        this.H = atbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(gl.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, gl.M(6.0f), 0, 0);
    }

    public static void d(uua uuaVar, float f) {
        float f2 = f * 100.0f;
        vua vuaVar = uuaVar.m;
        if (vuaVar == null || f2 != ((float) vuaVar.i)) {
            uuaVar.d();
            vua vuaVar2 = new vua(f2);
            vuaVar2.b(500.0f);
            vuaVar2.a(1.0f);
            vuaVar2.i = f2;
            uuaVar.m = vuaVar2;
            uuaVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.H6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.q7));
        hashSet.add(Integer.valueOf(etb.k6));
        hashSet.add(Integer.valueOf(etb.l6));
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
        int i = etb.H6;
        atb atbVar = this.H;
        int f = yn2.f((!this.E || this.G) ? this.n : 0.0f, etb.v0(i, atbVar), etb.v0(etb.I6, atbVar));
        int i2 = etb.q7;
        this.d.setColor(yn2.f(this.s, f, etb.v0(i2, atbVar)));
        setColor(yn2.f(this.s, yn2.f((!this.E || this.G) ? this.f : 0.0f, etb.v0(etb.k6, atbVar), etb.v0(etb.l6, atbVar)), etb.v0(i2, atbVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = etb.H6;
        atb atbVar = this.H;
        int f2 = yn2.f((!this.E || this.G) ? this.n : 0.0f, etb.v0(i, atbVar), etb.v0(etb.I6, atbVar));
        int i2 = etb.q7;
        int f3 = yn2.f(this.s, f2, etb.v0(i2, atbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = yn2.f(this.s, yn2.f((!this.E || this.G) ? this.f : 0.0f, etb.v0(etb.k6, atbVar), etb.v0(etb.l6, atbVar)), etb.v0(i2, atbVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - gl.M(1.75f));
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
        float A = z ? nf4.A(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * A;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(gl.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - gl.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), paint);
        canvas.restore();
        float M = gl.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M;
        canvas.drawLine(((((M + measureText) + gl.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - gl.M(6.0f), paddingTop2, paint);
        float M2 = f7 + gl.M(4.0f);
        canvas.drawLine(M, paddingTop2, ((M - M2) * (z ? this.n : 1.0f)) + M2, paddingTop2, paint);
        canvas.save();
        canvas.scale(A, A, gl.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, gl.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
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
            zd4.g(e, true);
        }
    }
}
