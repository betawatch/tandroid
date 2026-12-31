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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class m08 extends FrameLayout implements tue {
    public static final hpa M;
    public static final hpa N;
    public static final hpa O;
    public boolean H;
    public boolean I;
    public boolean J;
    public final wue K;
    public float L;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final ata e;
    public float f;
    public final ata h;
    public float n;
    public final ata r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        hpa hpaVar = new hpa(new xi7((byte) 14), new xi7((byte) 15));
        hpaVar.c = 100.0f;
        M = hpaVar;
        hpa hpaVar2 = new hpa(new xi7((byte) 16), new xi7((byte) 17));
        hpaVar2.c = 100.0f;
        N = hpaVar2;
        hpa hpaVar3 = new hpa(new xi7((byte) 18), new xi7((byte) 19));
        hpaVar3.c = 100.0f;
        O = hpaVar3;
    }

    public m08(Context context, wue wueVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new ata(this, M);
        this.h = new ata(this, N);
        this.r = new ata(this, O);
        float max = Math.max(2, pm.M(0.5f));
        this.w = max;
        this.x = pm.M(1.6667f);
        this.K = wueVar;
        setWillNotDraw(false);
        textPaint.setTextSize(pm.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, pm.M(6.0f), 0, 0);
    }

    public static void d(ata ataVar, float f) {
        float f2 = f * 100.0f;
        bta btaVar = ataVar.m;
        if (btaVar == null || f2 != ((float) btaVar.i)) {
            ataVar.d();
            bta btaVar2 = new bta(f2);
            btaVar2.b(500.0f);
            btaVar2.a(1.0f);
            btaVar2.i = f2;
            ataVar.m = btaVar2;
            ataVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.B6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.k7));
        hashSet.add(Integer.valueOf(ave.e6));
        hashSet.add(Integer.valueOf(ave.f6));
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
        int i = ave.B6;
        wue wueVar = this.K;
        int f = en2.f((!this.H || this.J) ? this.n : 0.0f, ave.u0(i, wueVar), ave.u0(ave.C6, wueVar));
        int i2 = ave.k7;
        this.d.setColor(en2.f(this.s, f, ave.u0(i2, wueVar)));
        setColor(en2.f(this.s, en2.f((!this.H || this.J) ? this.f : 0.0f, ave.u0(ave.e6, wueVar), ave.u0(ave.f6, wueVar)), ave.u0(i2, wueVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = ave.B6;
        wue wueVar = this.K;
        int f2 = en2.f((!this.H || this.J) ? this.n : 0.0f, ave.u0(i, wueVar), ave.u0(ave.C6, wueVar));
        int i2 = ave.k7;
        int f3 = en2.f(this.s, f2, ave.u0(i2, wueVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = en2.f(this.s, en2.f((!this.H || this.J) ? this.f : 0.0f, ave.u0(ave.e6, wueVar), ave.u0(ave.f6, wueVar)), ave.u0(i2, wueVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - pm.M(1.75f));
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
        float A = z ? of4.A(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * A;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(pm.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - pm.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), paint);
        canvas.restore();
        float M2 = pm.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M2;
        canvas.drawLine(((((M2 + measureText) + pm.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - pm.M(6.0f), paddingTop2, paint);
        float M3 = f7 + pm.M(4.0f);
        canvas.drawLine(M2, paddingTop2, ((M2 - M3) * (z ? this.n : 1.0f)) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(A, A, pm.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, pm.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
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
            qe4.g(e, true);
        }
    }
}
