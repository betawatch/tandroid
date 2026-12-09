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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class c28 extends FrameLayout implements fwb {
    public static final nua J;
    public static final nua K;
    public static final nua L;
    public boolean E;
    public boolean F;
    public boolean G;
    public final iwb H;
    public float I;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final fya e;
    public float f;
    public final fya h;
    public float n;
    public final fya r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        nua nuaVar = new nua(new yt7((byte) 9), new yt7((byte) 10));
        nuaVar.c = 100.0f;
        J = nuaVar;
        nua nuaVar2 = new nua(new yt7((byte) 11), new yt7((byte) 12));
        nuaVar2.c = 100.0f;
        K = nuaVar2;
        nua nuaVar3 = new nua(new yt7((byte) 13), new yt7((byte) 14));
        nuaVar3.c = 100.0f;
        L = nuaVar3;
    }

    public c28(Context context, iwb iwbVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new fya(this, J);
        this.h = new fya(this, K);
        this.r = new fya(this, L);
        float max = Math.max(2, bm.M(0.5f));
        this.w = max;
        this.x = bm.M(1.6667f);
        this.H = iwbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(bm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, bm.M(6.0f), 0, 0);
    }

    public static void d(fya fyaVar, float f) {
        float f2 = f * 100.0f;
        gya gyaVar = fyaVar.m;
        if (gyaVar == null || f2 != ((float) gyaVar.i)) {
            fyaVar.d();
            gya gyaVar2 = new gya(f2);
            gyaVar2.b(500.0f);
            gyaVar2.a(1.0f);
            gyaVar2.i = f2;
            fyaVar.m = gyaVar2;
            fyaVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.H6));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.q7));
        hashSet.add(Integer.valueOf(nwb.k6));
        hashSet.add(Integer.valueOf(nwb.l6));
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
        int i = nwb.H6;
        iwb iwbVar = this.H;
        int f = vo2.f((!this.E || this.G) ? this.n : 0.0f, nwb.w0(i, iwbVar), nwb.w0(nwb.I6, iwbVar));
        int i2 = nwb.q7;
        this.d.setColor(vo2.f(this.s, f, nwb.w0(i2, iwbVar)));
        setColor(vo2.f(this.s, vo2.f((!this.E || this.G) ? this.f : 0.0f, nwb.w0(nwb.k6, iwbVar), nwb.w0(nwb.l6, iwbVar)), nwb.w0(i2, iwbVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = nwb.H6;
        iwb iwbVar = this.H;
        int f2 = vo2.f((!this.E || this.G) ? this.n : 0.0f, nwb.w0(i, iwbVar), nwb.w0(nwb.I6, iwbVar));
        int i2 = nwb.q7;
        int f3 = vo2.f(this.s, f2, nwb.w0(i2, iwbVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = vo2.f(this.s, vo2.f((!this.E || this.G) ? this.f : 0.0f, nwb.w0(nwb.k6, iwbVar), nwb.w0(nwb.l6, iwbVar)), nwb.w0(i2, iwbVar));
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
        float A = z ? bh4.A(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * A;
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
        canvas.scale(A, A, bm.M(18.0f) + getPaddingLeft(), f6);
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
            mf4.g(e, true);
        }
    }
}
