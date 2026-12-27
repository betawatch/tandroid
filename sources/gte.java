// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gte extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public final RectF K;
    public boolean L;
    public String M;
    public final TextPaint N;
    public final bqd a;
    public final c02 b;
    public final n7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final hp n;
    public final hv8 r;
    public LinearGradient s;
    public final Matrix w;
    public final go x;
    public final go y;

    public gte(Context context, bqd bqdVar, c02 c02Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        c93 c93Var = c93.h;
        this.x = new go(this, 0L, 420L, c93Var);
        this.y = new go(this, 0L, 200L, c93Var);
        this.I = -1.0f;
        this.J = 1.0f;
        this.K = new RectF();
        this.M = "0:01";
        this.N = new TextPaint(1);
        this.a = bqdVar;
        this.b = c02Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        hp hpVar = new hp(false, false, false);
        this.n = hpVar;
        hpVar.n(0.35f, 260L, c93Var);
        hpVar.setCallback(this);
        hpVar.w(an.M(14.0f));
        hpVar.x(an.r1("fonts/rmedium.ttf"));
        hpVar.N = an.q.x;
        hv8 hv8Var = new hv8(10);
        this.r = hv8Var;
        hv8Var.f = this;
        hv8Var.setCallback(this);
        hv8Var.h = 260.0f;
        textPaint.setTextSize(an.M(15.0f));
        n7 n7Var = new n7((byte) 11, context, this);
        this.c = n7Var;
        n7Var.setBackground(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setTextSize(1, pwa.S0);
        n7Var.setMaxLines(6);
        n7Var.setGravity(51);
        n7Var.setImeOptions(TLObject.FLAG_28);
        n7Var.setInputType(147457);
        n7Var.setCursorSize(an.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setHint("Nothing recognised — type here");
        n7Var.setVisibility(8);
        n7Var.setAlpha(0.0f);
        addView(n7Var, hyg.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int u0 = fqd.u0(fqd.Je, bqdVar);
        int i = fqd.Fe;
        n7Var.setTextColor(fqd.u0(i, bqdVar));
        n7Var.setHintTextColor(fqd.u0(fqd.Ge, bqdVar));
        n7Var.setCursorColor(u0);
        n7Var.setHandlesColor(u0);
        n7Var.setHighlightColor(fqd.q1(0.25f, u0));
        textPaint.setColor(fqd.q1(0.5f, fqd.u0(i, bqdVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(an.M(44.0f));
    }

    public final float a() {
        c02 c02Var = this.b;
        if (c02Var != null) {
            ChatActivityEnterView chatActivityEnterView = c02Var.a;
            float f = ChatActivityEnterView.s9;
            float k1 = chatActivityEnterView.k1(this);
            if (!Float.isNaN(k1)) {
                return k1;
            }
        }
        if (this.I <= 0.0f) {
            return 0.0f;
        }
        return getHeight() - this.I;
    }

    public final boolean b(MotionEvent motionEvent) {
        RectF rectF = an.P;
        rectF.set(this.K);
        rectF.inset(-an.M(6.0f), -an.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.M = an.h0(Math.max(1, i), false, false);
        float M = an.M(14.0f);
        TextPaint textPaint = this.N;
        textPaint.setTextSize(M);
        textPaint.setTypeface(an.r1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        km9 km9Var;
        int i = fqd.Je;
        bqd bqdVar = this.a;
        int u0 = fqd.u0(i, bqdVar);
        go goVar = this.x;
        goVar.getClass();
        float f = goVar.f(false, 0.0f);
        float a = a();
        float e = this.y.e(this.L);
        n7 n7Var = this.c;
        n7Var.setTranslationY(a);
        float M = n7Var.getVisibility() == 0 ? an.M(11.0f) + n7Var.getBottom() : an.M(44.0f);
        float max = M > ((float) (an.M(44.0f) + 1)) ? Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - an.M(44.0f)) / (M - an.M(44.0f)))) : 1.0f;
        boolean z = this.H;
        float f2 = this.J;
        if (z) {
            f2 *= f2 * f2;
        }
        n7Var.setAlpha(Math.min(f, max * max) * f2);
        float M2 = an.M(26.0f);
        float M3 = an.M(36.0f);
        String str = this.M;
        Paint paint = this.N;
        float measureText = paint.measureText(str) + M3;
        float M4 = an.M(8.0f);
        float f3 = M2 / 2.0f;
        float V1 = an.V1(an.M(22.0f), an.M(8.0f) + f3, f) + a;
        float f4 = measureText + M4;
        RectF rectF = this.K;
        rectF.set(M4, V1 - f3, f4, V1 + f3);
        float V12 = (1.0f - (e * 0.06f)) * an.V1(0.7f, 1.0f, this.J);
        canvas.save();
        canvas.scale(V12, V12, rectF.left, rectF.centerY());
        boolean z2 = this.H;
        float f5 = this.J;
        if (z2) {
            f5 *= f5;
        }
        int q1 = fqd.q1(0.12f * f5, u0);
        Paint paint2 = this.d;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        int M5 = an.M(10.0f);
        c02 c02Var = this.b;
        boolean z3 = (c02Var == null || (km9Var = c02Var.a.l1) == null || !km9Var.g()) ? false : true;
        hv8 hv8Var = this.r;
        hv8Var.a(z3, true);
        hv8Var.a.setColor(u0);
        hv8Var.g = (int) (f5 * 255.0f);
        float f6 = M5 / 2.0f;
        hv8Var.setBounds((int) (rectF.left + an.M(10.0f)), (int) (V1 - f6), ((int) (rectF.left + an.M(10.0f))) + M5, (int) (f6 + V1));
        hv8Var.draw(canvas);
        paint.setColor(fqd.q1(f5, u0));
        canvas.drawText(this.M, rectF.left + an.M(26.0f), V1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f7 = (1.0f - f) * this.J;
        if (f7 > 0.0f) {
            float M6 = f4 + an.M(12.0f);
            float width = getWidth() - an.M(12.0f);
            float f8 = (-an.M(6.0f)) * f;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f7));
            int i2 = fqd.Fe;
            paint3.setColor(fqd.q1(0.5f * f7, fqd.u0(i2, bqdVar)));
            canvas.drawText("Transcribing…", M6, an.M(19.0f) + a + f8, paint3);
            float M7 = a + an.M(28.0f) + f8;
            int u02 = fqd.u0(i2, bqdVar);
            int q12 = fqd.q1(0.08f * f7, u02);
            Paint paint4 = this.e;
            paint4.setColor(q12);
            RectF rectF2 = an.P;
            rectF2.set(M6, M7, width, an.M(6.0f) + M7);
            canvas.drawRoundRect(rectF2, an.M(3.0f), an.M(3.0f), paint4);
            float f9 = width - M6;
            if (f9 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, an.M(90.0f), 0.0f, new int[]{0, fqd.q1(0.14f, u02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float interpolation = (c93.j.getInterpolation((SystemClock.elapsedRealtime() % 1300) / 1300.0f) * (f9 + an.M(90.0f))) + (M6 - an.M(90.0f));
                Matrix matrix = this.w;
                matrix.setTranslate(interpolation, 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f7 * 255.0f));
                canvas.drawRoundRect(rectF2, an.M(3.0f), an.M(3.0f), paint5);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    public String getText() {
        n7 n7Var = this.c;
        return n7Var.getText() == null ? "" : n7Var.getText().toString();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && b(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.c.setTranslationY(a());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), an.M(44.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        c02 c02Var;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (!b(motionEvent)) {
                return false;
            }
            this.L = true;
            invalidate();
            return true;
        }
        if ((actionMasked != 1 && actionMasked != 3) || !this.L) {
            return this.L;
        }
        this.L = false;
        if (actionMasked == 1 && (c02Var = this.b) != null) {
            ChatActivityEnterView chatActivityEnterView = c02Var.a;
            km9 km9Var = chatActivityEnterView.l1;
            if (km9Var != null) {
                km9Var.setPlaying(!km9Var.g());
            }
            gte gteVar = chatActivityEnterView.V1;
            if (gteVar != null) {
                gteVar.invalidate();
            }
        }
        invalidate();
        return true;
    }

    public void setCollapsing(boolean z) {
        if (this.H != z) {
            this.H = z;
            requestLayout();
        }
    }

    public void setModeProgress(float f) {
        this.J = f;
        invalidate();
    }

    public void setVisibleHeight(float f) {
        if (this.I != f) {
            this.I = f;
            this.c.setTranslationY(a());
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.n || drawable == this.r || super.verifyDrawable(drawable);
    }
}
