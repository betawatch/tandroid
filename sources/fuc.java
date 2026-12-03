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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fuc extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public final RectF H;
    public boolean I;
    public String J;
    public final TextPaint K;
    public final stb a;
    public final iy1 b;
    public final l7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final tn n;
    public final sk8 r;
    public LinearGradient s;
    public final Matrix w;
    public final tm x;
    public final tm y;

    public fuc(Context context, stb stbVar, iy1 iy1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        j63 j63Var = j63.h;
        this.x = new tm(this, 0L, 420L, j63Var);
        this.y = new tm(this, 0L, 200L, j63Var);
        this.F = -1.0f;
        this.G = 1.0f;
        this.H = new RectF();
        this.J = "0:01";
        this.K = new TextPaint(1);
        this.a = stbVar;
        this.b = iy1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        tn tnVar = new tn(false, false, false);
        this.n = tnVar;
        tnVar.n(0.35f, 260L, j63Var);
        tnVar.setCallback(this);
        tnVar.w(ol.M(14.0f));
        tnVar.x(ol.o1("fonts/rmedium.ttf"));
        tnVar.N = ol.q.x;
        sk8 sk8Var = new sk8(10);
        this.r = sk8Var;
        sk8Var.f = this;
        sk8Var.setCallback(this);
        sk8Var.h = 260.0f;
        textPaint.setTextSize(ol.M(15.0f));
        l7 l7Var = new l7((byte) 11, context, this);
        this.c = l7Var;
        l7Var.setBackground(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setTextSize(1, mka.R0);
        l7Var.setMaxLines(6);
        l7Var.setGravity(51);
        l7Var.setImeOptions(TLObject.FLAG_28);
        l7Var.setInputType(147457);
        l7Var.setCursorSize(ol.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setHint("Nothing recognised — type here");
        l7Var.setVisibility(8);
        l7Var.setAlpha(0.0f);
        addView(l7Var, tye.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int v0 = xtb.v0(xtb.Pe, stbVar);
        int i = xtb.Le;
        l7Var.setTextColor(xtb.v0(i, stbVar));
        l7Var.setHintTextColor(xtb.v0(xtb.Me, stbVar));
        l7Var.setCursorColor(v0);
        l7Var.setHandlesColor(v0);
        l7Var.setHighlightColor(xtb.p1(0.25f, v0));
        textPaint.setColor(xtb.p1(0.5f, xtb.v0(i, stbVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(ol.M(44.0f));
    }

    public final float a() {
        iy1 iy1Var = this.b;
        if (iy1Var != null) {
            float e1 = iy1Var.a.e1(this);
            if (!Float.isNaN(e1)) {
                return e1;
            }
        }
        if (this.F <= 0.0f) {
            return 0.0f;
        }
        return getHeight() - this.F;
    }

    public final boolean b(MotionEvent motionEvent) {
        RectF rectF = ol.P;
        rectF.set(this.H);
        rectF.inset(-ol.M(6.0f), -ol.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.J = ol.h0(Math.max(1, i), false, false);
        float M = ol.M(14.0f);
        TextPaint textPaint = this.K;
        textPaint.setTextSize(M);
        textPaint.setTypeface(ol.o1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gb9 gb9Var;
        int i = xtb.Pe;
        stb stbVar = this.a;
        int v0 = xtb.v0(i, stbVar);
        tm tmVar = this.x;
        tmVar.getClass();
        float e = tmVar.e(false, 0.0f);
        float a = a();
        float d = this.y.d(this.I);
        l7 l7Var = this.c;
        l7Var.setTranslationY(a);
        float M = l7Var.getVisibility() == 0 ? ol.M(11.0f) + l7Var.getBottom() : ol.M(44.0f);
        float max = M > ((float) (ol.M(44.0f) + 1)) ? Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - ol.M(44.0f)) / (M - ol.M(44.0f)))) : 1.0f;
        boolean z = this.E;
        float f = this.G;
        if (z) {
            f *= f * f;
        }
        l7Var.setAlpha(Math.min(e, max * max) * f);
        float M2 = ol.M(26.0f);
        float M3 = ol.M(36.0f);
        String str = this.J;
        Paint paint = this.K;
        float measureText = paint.measureText(str) + M3;
        float M4 = ol.M(8.0f);
        float f2 = M2 / 2.0f;
        float S1 = ol.S1(ol.M(22.0f), ol.M(8.0f) + f2, e) + a;
        float f3 = measureText + M4;
        RectF rectF = this.H;
        rectF.set(M4, S1 - f2, f3, S1 + f2);
        float S12 = (1.0f - (d * 0.06f)) * ol.S1(0.7f, 1.0f, this.G);
        canvas.save();
        canvas.scale(S12, S12, rectF.left, rectF.centerY());
        boolean z2 = this.E;
        float f4 = this.G;
        if (z2) {
            f4 *= f4;
        }
        int p1 = xtb.p1(0.12f * f4, v0);
        Paint paint2 = this.d;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f2, f2, paint2);
        int M5 = ol.M(10.0f);
        iy1 iy1Var = this.b;
        boolean z3 = (iy1Var == null || (gb9Var = iy1Var.a.i1) == null || !gb9Var.g()) ? false : true;
        sk8 sk8Var = this.r;
        sk8Var.a(z3, true);
        sk8Var.a.setColor(v0);
        sk8Var.g = (int) (f4 * 255.0f);
        float f5 = M5 / 2.0f;
        sk8Var.setBounds((int) (rectF.left + ol.M(10.0f)), (int) (S1 - f5), ((int) (rectF.left + ol.M(10.0f))) + M5, (int) (f5 + S1));
        sk8Var.draw(canvas);
        paint.setColor(xtb.p1(f4, v0));
        canvas.drawText(this.J, rectF.left + ol.M(26.0f), S1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f6 = (1.0f - e) * this.G;
        if (f6 > 0.0f) {
            float M6 = f3 + ol.M(12.0f);
            float width = getWidth() - ol.M(12.0f);
            float f7 = (-ol.M(6.0f)) * e;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f6));
            int i2 = xtb.Le;
            paint3.setColor(xtb.p1(0.5f * f6, xtb.v0(i2, stbVar)));
            canvas.drawText("Transcribing…", M6, ol.M(19.0f) + a + f7, paint3);
            float M7 = a + ol.M(28.0f) + f7;
            int v02 = xtb.v0(i2, stbVar);
            int p12 = xtb.p1(0.08f * f6, v02);
            Paint paint4 = this.e;
            paint4.setColor(p12);
            RectF rectF2 = ol.P;
            rectF2.set(M6, M7, width, ol.M(6.0f) + M7);
            canvas.drawRoundRect(rectF2, ol.M(3.0f), ol.M(3.0f), paint4);
            float f8 = width - M6;
            if (f8 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, ol.M(90.0f), 0.0f, new int[]{0, xtb.p1(0.14f, v02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float interpolation = (j63.j.getInterpolation((SystemClock.elapsedRealtime() % 1300) / 1300.0f) * (f8 + ol.M(90.0f))) + (M6 - ol.M(90.0f));
                Matrix matrix = this.w;
                matrix.setTranslate(interpolation, 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f6 * 255.0f));
                canvas.drawRoundRect(rectF2, ol.M(3.0f), ol.M(3.0f), paint5);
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
        setMeasuredDimension(getMeasuredWidth(), ol.M(44.0f));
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
            gb9 gb9Var = chatActivityEnterView.i1;
            if (gb9Var != null) {
                gb9Var.setPlaying(!gb9Var.g());
            }
            fuc fucVar = chatActivityEnterView.S1;
            if (fucVar != null) {
                fucVar.invalidate();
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
