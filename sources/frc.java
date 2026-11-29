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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class frc extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public final RectF H;
    public boolean I;
    public String J;
    public final TextPaint K;
    public final wqb a;
    public final hy1 b;
    public final l7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final io n;
    public final xh8 r;
    public LinearGradient s;
    public final Matrix w;
    public final mn x;
    public final mn y;

    public frc(Context context, wqb wqbVar, hy1 hy1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        r53 r53Var = r53.h;
        this.x = new mn(this, 0L, 420L, r53Var);
        this.y = new mn(this, 0L, 200L, r53Var);
        this.F = -1.0f;
        this.G = 1.0f;
        this.H = new RectF();
        this.J = "0:01";
        this.K = new TextPaint(1);
        this.a = wqbVar;
        this.b = hy1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        io ioVar = new io(false, false, false);
        this.n = ioVar;
        ioVar.n(0.35f, 260L, r53Var);
        ioVar.setCallback(this);
        ioVar.w(hm.L(14.0f));
        ioVar.x(hm.n1("fonts/rmedium.ttf"));
        ioVar.N = hm.q.x;
        xh8 xh8Var = new xh8(10);
        this.r = xh8Var;
        xh8Var.f = this;
        xh8Var.setCallback(this);
        xh8Var.h = 260.0f;
        textPaint.setTextSize(hm.L(15.0f));
        l7 l7Var = new l7((byte) 11, context, this);
        this.c = l7Var;
        l7Var.setBackground(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setTextSize(1, rha.S0);
        l7Var.setMaxLines(6);
        l7Var.setGravity(51);
        l7Var.setImeOptions(TLObject.FLAG_28);
        l7Var.setInputType(147457);
        l7Var.setCursorSize(hm.L(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setHint("Nothing recognised — type here");
        l7Var.setVisibility(8);
        l7Var.setAlpha(0.0f);
        addView(l7Var, dve.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int v0 = brb.v0(brb.Pe, wqbVar);
        int i = brb.Le;
        l7Var.setTextColor(brb.v0(i, wqbVar));
        l7Var.setHintTextColor(brb.v0(brb.Me, wqbVar));
        l7Var.setCursorColor(v0);
        l7Var.setHandlesColor(v0);
        l7Var.setHighlightColor(brb.p1(0.25f, v0));
        textPaint.setColor(brb.p1(0.5f, brb.v0(i, wqbVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(hm.L(44.0f));
    }

    public final float a() {
        hy1 hy1Var = this.b;
        if (hy1Var != null) {
            float g1 = hy1Var.a.g1(this);
            if (!Float.isNaN(g1)) {
                return g1;
            }
        }
        if (this.F <= 0.0f) {
            return 0.0f;
        }
        return getHeight() - this.F;
    }

    public final boolean b(MotionEvent motionEvent) {
        RectF rectF = hm.P;
        rectF.set(this.H);
        rectF.inset(-hm.L(6.0f), -hm.L(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.J = hm.g0(Math.max(1, i), false, false);
        float L = hm.L(14.0f);
        TextPaint textPaint = this.K;
        textPaint.setTextSize(L);
        textPaint.setTypeface(hm.n1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        m89 m89Var;
        int i = brb.Pe;
        wqb wqbVar = this.a;
        int v0 = brb.v0(i, wqbVar);
        mn mnVar = this.x;
        mnVar.getClass();
        float e = mnVar.e(false, 0.0f);
        float a = a();
        float d = this.y.d(this.I);
        l7 l7Var = this.c;
        l7Var.setTranslationY(a);
        float L = l7Var.getVisibility() == 0 ? hm.L(11.0f) + l7Var.getBottom() : hm.L(44.0f);
        float max = L > ((float) (hm.L(44.0f) + 1)) ? Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - hm.L(44.0f)) / (L - hm.L(44.0f)))) : 1.0f;
        boolean z = this.E;
        float f = this.G;
        if (z) {
            f *= f * f;
        }
        l7Var.setAlpha(Math.min(e, max * max) * f);
        float L2 = hm.L(26.0f);
        float L3 = hm.L(36.0f);
        String str = this.J;
        Paint paint = this.K;
        float measureText = paint.measureText(str) + L3;
        float L4 = hm.L(8.0f);
        float f2 = L2 / 2.0f;
        float R1 = hm.R1(hm.L(22.0f), hm.L(8.0f) + f2, e) + a;
        float f3 = measureText + L4;
        RectF rectF = this.H;
        rectF.set(L4, R1 - f2, f3, R1 + f2);
        float R12 = (1.0f - (d * 0.06f)) * hm.R1(0.7f, 1.0f, this.G);
        canvas.save();
        canvas.scale(R12, R12, rectF.left, rectF.centerY());
        boolean z2 = this.E;
        float f4 = this.G;
        if (z2) {
            f4 *= f4;
        }
        int p1 = brb.p1(0.12f * f4, v0);
        Paint paint2 = this.d;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f2, f2, paint2);
        int L5 = hm.L(10.0f);
        hy1 hy1Var = this.b;
        boolean z3 = (hy1Var == null || (m89Var = hy1Var.a.i1) == null || !m89Var.g()) ? false : true;
        xh8 xh8Var = this.r;
        xh8Var.a(z3, true);
        xh8Var.a.setColor(v0);
        xh8Var.g = (int) (f4 * 255.0f);
        float f5 = L5 / 2.0f;
        xh8Var.setBounds((int) (rectF.left + hm.L(10.0f)), (int) (R1 - f5), ((int) (rectF.left + hm.L(10.0f))) + L5, (int) (f5 + R1));
        xh8Var.draw(canvas);
        paint.setColor(brb.p1(f4, v0));
        canvas.drawText(this.J, rectF.left + hm.L(26.0f), R1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f6 = (1.0f - e) * this.G;
        if (f6 > 0.0f) {
            float L6 = f3 + hm.L(12.0f);
            float width = getWidth() - hm.L(12.0f);
            float f7 = (-hm.L(6.0f)) * e;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f6));
            int i2 = brb.Le;
            paint3.setColor(brb.p1(0.5f * f6, brb.v0(i2, wqbVar)));
            canvas.drawText("Transcribing…", L6, hm.L(19.0f) + a + f7, paint3);
            float L7 = a + hm.L(28.0f) + f7;
            int v02 = brb.v0(i2, wqbVar);
            int p12 = brb.p1(0.08f * f6, v02);
            Paint paint4 = this.e;
            paint4.setColor(p12);
            RectF rectF2 = hm.P;
            rectF2.set(L6, L7, width, hm.L(6.0f) + L7);
            canvas.drawRoundRect(rectF2, hm.L(3.0f), hm.L(3.0f), paint4);
            float f8 = width - L6;
            if (f8 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, hm.L(90.0f), 0.0f, new int[]{0, brb.p1(0.14f, v02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float interpolation = (r53.j.getInterpolation((SystemClock.elapsedRealtime() % 1300) / 1300.0f) * (f8 + hm.L(90.0f))) + (L6 - hm.L(90.0f));
                Matrix matrix = this.w;
                matrix.setTranslate(interpolation, 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f6 * 255.0f));
                canvas.drawRoundRect(rectF2, hm.L(3.0f), hm.L(3.0f), paint5);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    public String getText() {
        l7 l7Var = this.c;
        return l7Var.getText() == null ? "" : l7Var.getText().toString();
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
        setMeasuredDimension(getMeasuredWidth(), hm.L(44.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hy1 hy1Var;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (!b(motionEvent)) {
                return false;
            }
            this.I = true;
            invalidate();
            return true;
        }
        if ((actionMasked != 1 && actionMasked != 3) || !this.I) {
            return this.I;
        }
        this.I = false;
        if (actionMasked == 1 && (hy1Var = this.b) != null) {
            ChatActivityEnterView chatActivityEnterView = hy1Var.a;
            m89 m89Var = chatActivityEnterView.i1;
            if (m89Var != null) {
                m89Var.setPlaying(!m89Var.g());
            }
            frc frcVar = chatActivityEnterView.S1;
            if (frcVar != null) {
                frcVar.invalidate();
            }
        }
        invalidate();
        return true;
    }

    public void setCollapsing(boolean z) {
        if (this.E != z) {
            this.E = z;
            requestLayout();
        }
    }

    public void setModeProgress(float f) {
        this.G = f;
        invalidate();
    }

    public void setVisibleHeight(float f) {
        if (this.F != f) {
            this.F = f;
            this.c.setTranslationY(a());
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.n || drawable == this.r || super.verifyDrawable(drawable);
    }
}
