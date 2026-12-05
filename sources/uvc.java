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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uvc extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public final RectF H;
    public boolean I;
    public String J;
    public final TextPaint K;
    public final hvb a;
    public final iy1 b;
    public final m7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final un n;
    public final zl8 r;
    public LinearGradient s;
    public final Matrix w;
    public final um x;
    public final um y;

    public uvc(Context context, hvb hvbVar, iy1 iy1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        j63 j63Var = j63.h;
        this.x = new um(this, 0L, 420L, j63Var);
        this.y = new um(this, 0L, 200L, j63Var);
        this.F = -1.0f;
        this.G = 1.0f;
        this.H = new RectF();
        this.J = "0:01";
        this.K = new TextPaint(1);
        this.a = hvbVar;
        this.b = iy1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        un unVar = new un(false, false, false);
        this.n = unVar;
        unVar.n(0.35f, 260L, j63Var);
        unVar.setCallback(this);
        unVar.w(pl.M(14.0f));
        unVar.x(pl.p1("fonts/rmedium.ttf"));
        unVar.N = pl.q.x;
        zl8 zl8Var = new zl8(10);
        this.r = zl8Var;
        zl8Var.f = this;
        zl8Var.setCallback(this);
        zl8Var.h = 260.0f;
        textPaint.setTextSize(pl.M(15.0f));
        m7 m7Var = new m7((byte) 11, context, this);
        this.c = m7Var;
        m7Var.setBackground(null);
        m7Var.setPadding(0, 0, 0, 0);
        m7Var.setTextSize(1, tla.R0);
        m7Var.setMaxLines(6);
        m7Var.setGravity(51);
        m7Var.setImeOptions(TLObject.FLAG_28);
        m7Var.setInputType(147457);
        m7Var.setCursorSize(pl.M(20.0f));
        m7Var.setCursorWidth(1.5f);
        m7Var.setHint("Nothing recognised — type here");
        m7Var.setVisibility(8);
        m7Var.setAlpha(0.0f);
        addView(m7Var, j0f.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int v0 = lvb.v0(lvb.Pe, hvbVar);
        int i = lvb.Le;
        m7Var.setTextColor(lvb.v0(i, hvbVar));
        m7Var.setHintTextColor(lvb.v0(lvb.Me, hvbVar));
        m7Var.setCursorColor(v0);
        m7Var.setHandlesColor(v0);
        m7Var.setHighlightColor(lvb.p1(0.25f, v0));
        textPaint.setColor(lvb.p1(0.5f, lvb.v0(i, hvbVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(pl.M(44.0f));
    }

    public final float a() {
        iy1 iy1Var = this.b;
        if (iy1Var != null) {
            float d1 = iy1Var.a.d1(this);
            if (!Float.isNaN(d1)) {
                return d1;
            }
        }
        if (this.F <= 0.0f) {
            return 0.0f;
        }
        return getHeight() - this.F;
    }

    public final boolean b(MotionEvent motionEvent) {
        RectF rectF = pl.P;
        rectF.set(this.H);
        rectF.inset(-pl.M(6.0f), -pl.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.J = pl.h0(Math.max(1, i), false, false);
        float M = pl.M(14.0f);
        TextPaint textPaint = this.K;
        textPaint.setTextSize(M);
        textPaint.setTypeface(pl.p1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        oc9 oc9Var;
        int i = lvb.Pe;
        hvb hvbVar = this.a;
        int v0 = lvb.v0(i, hvbVar);
        um umVar = this.x;
        umVar.getClass();
        float e = umVar.e(false, 0.0f);
        float a = a();
        float d = this.y.d(this.I);
        m7 m7Var = this.c;
        m7Var.setTranslationY(a);
        float M = m7Var.getVisibility() == 0 ? pl.M(11.0f) + m7Var.getBottom() : pl.M(44.0f);
        float max = M > ((float) (pl.M(44.0f) + 1)) ? Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - pl.M(44.0f)) / (M - pl.M(44.0f)))) : 1.0f;
        boolean z = this.E;
        float f = this.G;
        if (z) {
            f *= f * f;
        }
        m7Var.setAlpha(Math.min(e, max * max) * f);
        float M2 = pl.M(26.0f);
        float M3 = pl.M(36.0f);
        String str = this.J;
        Paint paint = this.K;
        float measureText = paint.measureText(str) + M3;
        float M4 = pl.M(8.0f);
        float f2 = M2 / 2.0f;
        float T1 = pl.T1(pl.M(22.0f), pl.M(8.0f) + f2, e) + a;
        float f3 = measureText + M4;
        RectF rectF = this.H;
        rectF.set(M4, T1 - f2, f3, T1 + f2);
        float T12 = (1.0f - (d * 0.06f)) * pl.T1(0.7f, 1.0f, this.G);
        canvas.save();
        canvas.scale(T12, T12, rectF.left, rectF.centerY());
        boolean z2 = this.E;
        float f4 = this.G;
        if (z2) {
            f4 *= f4;
        }
        int p1 = lvb.p1(0.12f * f4, v0);
        Paint paint2 = this.d;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f2, f2, paint2);
        int M5 = pl.M(10.0f);
        iy1 iy1Var = this.b;
        boolean z3 = (iy1Var == null || (oc9Var = iy1Var.a.i1) == null || !oc9Var.g()) ? false : true;
        zl8 zl8Var = this.r;
        zl8Var.a(z3, true);
        zl8Var.a.setColor(v0);
        zl8Var.g = (int) (f4 * 255.0f);
        float f5 = M5 / 2.0f;
        zl8Var.setBounds((int) (rectF.left + pl.M(10.0f)), (int) (T1 - f5), ((int) (rectF.left + pl.M(10.0f))) + M5, (int) (f5 + T1));
        zl8Var.draw(canvas);
        paint.setColor(lvb.p1(f4, v0));
        canvas.drawText(this.J, rectF.left + pl.M(26.0f), T1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f6 = (1.0f - e) * this.G;
        if (f6 > 0.0f) {
            float M6 = f3 + pl.M(12.0f);
            float width = getWidth() - pl.M(12.0f);
            float f7 = (-pl.M(6.0f)) * e;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f6));
            int i2 = lvb.Le;
            paint3.setColor(lvb.p1(0.5f * f6, lvb.v0(i2, hvbVar)));
            canvas.drawText("Transcribing…", M6, pl.M(19.0f) + a + f7, paint3);
            float M7 = a + pl.M(28.0f) + f7;
            int v02 = lvb.v0(i2, hvbVar);
            int p12 = lvb.p1(0.08f * f6, v02);
            Paint paint4 = this.e;
            paint4.setColor(p12);
            RectF rectF2 = pl.P;
            rectF2.set(M6, M7, width, pl.M(6.0f) + M7);
            canvas.drawRoundRect(rectF2, pl.M(3.0f), pl.M(3.0f), paint4);
            float f8 = width - M6;
            if (f8 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pl.M(90.0f), 0.0f, new int[]{0, lvb.p1(0.14f, v02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float interpolation = (j63.j.getInterpolation((SystemClock.elapsedRealtime() % 1300) / 1300.0f) * (f8 + pl.M(90.0f))) + (M6 - pl.M(90.0f));
                Matrix matrix = this.w;
                matrix.setTranslate(interpolation, 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f6 * 255.0f));
                canvas.drawRoundRect(rectF2, pl.M(3.0f), pl.M(3.0f), paint5);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    public String getText() {
        m7 m7Var = this.c;
        return m7Var.getText() == null ? "" : m7Var.getText().toString();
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
        setMeasuredDimension(getMeasuredWidth(), pl.M(44.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        iy1 iy1Var;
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
        if (actionMasked == 1 && (iy1Var = this.b) != null) {
            ChatActivityEnterView chatActivityEnterView = iy1Var.a;
            oc9 oc9Var = chatActivityEnterView.i1;
            if (oc9Var != null) {
                oc9Var.setPlaying(!oc9Var.g());
            }
            uvc uvcVar = chatActivityEnterView.S1;
            if (uvcVar != null) {
                uvcVar.invalidate();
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
