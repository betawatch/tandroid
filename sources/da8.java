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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class da8 extends FrameLayout implements w6c {
    public static final n4b M;
    public static final n4b N;
    public static final n4b O;
    public boolean H;
    public boolean I;
    public boolean J;
    public final z6c K;
    public float L;
    public final RectF a;
    public String b;
    public final Paint c;
    public final TextPaint d;
    public final h8b e;
    public float f;
    public final h8b h;
    public float n;
    public final h8b r;
    public float s;
    public final float w;
    public final float x;
    public EditTextBoldCursor y;

    static {
        n4b n4bVar = new n4b(new rs7((byte) 15), new rs7((byte) 16));
        n4bVar.c = 100.0f;
        M = n4bVar;
        n4b n4bVar2 = new n4b(new rs7((byte) 17), new rs7((byte) 18));
        n4bVar2.c = 100.0f;
        N = n4bVar2;
        n4b n4bVar3 = new n4b(new rs7((byte) 19), new rs7((byte) 20));
        n4bVar3.c = 100.0f;
        O = n4bVar3;
    }

    public da8(Context context, z6c z6cVar) {
        super(context);
        this.a = new RectF();
        this.b = "";
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new h8b(this, M);
        this.h = new h8b(this, N);
        this.r = new h8b(this, O);
        float max = Math.max(2, cn.M(0.5f));
        this.w = max;
        this.x = cn.M(1.6667f);
        this.K = z6cVar;
        setWillNotDraw(false);
        textPaint.setTextSize(cn.M(16.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(max);
        f();
        setPadding(0, cn.M(6.0f), 0, 0);
    }

    public static void d(h8b h8bVar, float f) {
        float f2 = f * 100.0f;
        i8b i8bVar = h8bVar.m;
        if (i8bVar == null || f2 != ((float) i8bVar.i)) {
            h8bVar.d();
            i8b i8bVar2 = new i8b(f2);
            i8bVar2.b(500.0f);
            i8bVar2.a(1.0f);
            i8bVar2.i = f2;
            h8bVar.m = i8bVar2;
            h8bVar.h();
        }
    }

    private void setColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public final void a(float f) {
        d(this.r, f);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.B6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.k7));
        hashSet.add(Integer.valueOf(d7c.e6));
        hashSet.add(Integer.valueOf(d7c.f6));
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
        int i = d7c.B6;
        z6c z6cVar = this.K;
        int f = mr2.f((!this.H || this.J) ? this.n : 0.0f, d7c.u0(i, z6cVar), d7c.u0(d7c.C6, z6cVar));
        int i2 = d7c.k7;
        this.d.setColor(mr2.f(this.s, f, d7c.u0(i2, z6cVar)));
        setColor(mr2.f(this.s, mr2.f((!this.H || this.J) ? this.f : 0.0f, d7c.u0(d7c.e6, z6cVar), d7c.u0(d7c.f6, z6cVar)), d7c.u0(i2, z6cVar)));
    }

    public EditText getAttachedEditText() {
        return this.y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        int i = d7c.B6;
        z6c z6cVar = this.K;
        int f2 = mr2.f((!this.H || this.J) ? this.n : 0.0f, d7c.u0(i, z6cVar), d7c.u0(d7c.C6, z6cVar));
        int i2 = d7c.k7;
        int f3 = mr2.f(this.s, f2, d7c.u0(i2, z6cVar));
        TextPaint textPaint = this.d;
        textPaint.setColor(f3);
        int f4 = mr2.f(this.s, mr2.f((!this.H || this.J) ? this.f : 0.0f, d7c.u0(d7c.e6, z6cVar), d7c.u0(d7c.f6, z6cVar)), d7c.u0(i2, z6cVar));
        Paint paint = this.c;
        paint.setColor(f4);
        float paddingTop = getPaddingTop() + ((textPaint.getTextSize() / 2.0f) - cn.M(1.75f));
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
        float z2 = z ? pl4.z(1.0f, this.n, 0.25f, 0.75f) : 0.75f;
        float measureText = textPaint.measureText(this.b) * z2;
        canvas.save();
        RectF rectF = this.a;
        rectF.set(cn.M(10.0f) + getPaddingLeft(), getPaddingTop(), (getWidth() - cn.M(18.0f)) - getPaddingRight(), (strokeWidth * 2.0f) + getPaddingTop());
        canvas.clipRect(rectF, Region.Op.DIFFERENCE);
        rectF.set(getPaddingLeft() + strokeWidth, getPaddingTop() + strokeWidth, (getWidth() - strokeWidth) - getPaddingRight(), (getHeight() - strokeWidth) - getPaddingBottom());
        canvas.drawRoundRect(rectF, cn.M(8.0f), cn.M(8.0f), paint);
        canvas.restore();
        float M2 = cn.M(10.0f) + getPaddingLeft();
        float paddingTop2 = getPaddingTop() + strokeWidth;
        float f7 = (measureText / 2.0f) + M2;
        canvas.drawLine(((((M2 + measureText) + cn.M(10.0f)) - f7) * (z ? this.n : 1.0f)) + f7, paddingTop2, ((getWidth() - strokeWidth) - getPaddingRight()) - cn.M(6.0f), paddingTop2, paint);
        float M3 = f7 + cn.M(4.0f);
        canvas.drawLine(M2, paddingTop2, ((M2 - M3) * (z ? this.n : 1.0f)) + M3, paddingTop2, paint);
        canvas.save();
        canvas.scale(z2, z2, cn.M(18.0f) + getPaddingLeft(), f6);
        canvas.drawText(this.b, cn.M(14.0f) + getPaddingLeft() + f, f6, textPaint);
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
            rk4.g(e, true);
        }
    }
}
