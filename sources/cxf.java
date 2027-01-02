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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cxf extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public final RectF K;
    public boolean L;
    public String M;
    public final TextPaint N;
    public final ave a;
    public final ww1 b;
    public final n7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final wo n;
    public final bi8 r;
    public LinearGradient s;
    public final Matrix w;
    public final un x;
    public final un y;

    public cxf(Context context, ave aveVar, ww1 ww1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        q33 q33Var = q33.h;
        this.x = new un(this, 0L, 420L, q33Var);
        this.y = new un(this, 0L, 200L, q33Var);
        this.I = -1.0f;
        this.J = 1.0f;
        this.K = new RectF();
        this.M = "0:01";
        this.N = new TextPaint(1);
        this.a = aveVar;
        this.b = ww1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        wo woVar = new wo(false, false, false);
        this.n = woVar;
        woVar.n(0.35f, 260L, q33Var);
        woVar.setCallback(this);
        woVar.w(pm.M(14.0f));
        woVar.x(pm.r1("fonts/rmedium.ttf"));
        woVar.N = pm.q.x;
        bi8 bi8Var = new bi8(10);
        this.r = bi8Var;
        bi8Var.f = this;
        bi8Var.setCallback(this);
        bi8Var.h = 260.0f;
        textPaint.setTextSize(pm.M(15.0f));
        n7 n7Var = new n7((byte) 11, context, this);
        this.c = n7Var;
        n7Var.setBackground(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setTextSize(1, yda.S0);
        n7Var.setMaxLines(6);
        n7Var.setGravity(51);
        n7Var.setImeOptions(TLObject.FLAG_28);
        n7Var.setInputType(147457);
        n7Var.setCursorSize(pm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setHint("Nothing recognised — type here");
        n7Var.setVisibility(8);
        n7Var.setAlpha(0.0f);
        addView(n7Var, f2i.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int u0 = eve.u0(eve.Je, aveVar);
        int i = eve.Fe;
        n7Var.setTextColor(eve.u0(i, aveVar));
        n7Var.setHintTextColor(eve.u0(eve.Ge, aveVar));
        n7Var.setCursorColor(u0);
        n7Var.setHandlesColor(u0);
        n7Var.setHighlightColor(eve.q1(0.25f, u0));
        textPaint.setColor(eve.q1(0.5f, eve.u0(i, aveVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(pm.M(44.0f));
    }

    public final float a() {
        ww1 ww1Var = this.b;
        if (ww1Var != null) {
            ChatActivityEnterView chatActivityEnterView = ww1Var.a;
            float f = ChatActivityEnterView.s9;
            float l1 = chatActivityEnterView.l1(this);
            if (!Float.isNaN(l1)) {
                return l1;
            }
        }
        if (this.I <= 0.0f) {
            return 0.0f;
        }
        return getHeight() - this.I;
    }

    public final boolean b(MotionEvent motionEvent) {
        RectF rectF = pm.P;
        rectF.set(this.K);
        rectF.inset(-pm.M(6.0f), -pm.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.M = pm.h0(Math.max(1, i), false, false);
        float M = pm.M(14.0f);
        TextPaint textPaint = this.N;
        textPaint.setTextSize(M);
        textPaint.setTypeface(pm.r1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        w69 w69Var;
        int i = eve.Je;
        ave aveVar = this.a;
        int u0 = eve.u0(i, aveVar);
        un unVar = this.x;
        unVar.getClass();
        float f = unVar.f(false, 0.0f);
        float a = a();
        float e = this.y.e(this.L);
        n7 n7Var = this.c;
        n7Var.setTranslationY(a);
        float M = n7Var.getVisibility() == 0 ? pm.M(11.0f) + n7Var.getBottom() : pm.M(44.0f);
        float max = M > ((float) (pm.M(44.0f) + 1)) ? Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - pm.M(44.0f)) / (M - pm.M(44.0f)))) : 1.0f;
        boolean z = this.H;
        float f2 = this.J;
        if (z) {
            f2 *= f2 * f2;
        }
        n7Var.setAlpha(Math.min(f, max * max) * f2);
        float M2 = pm.M(26.0f);
        float M3 = pm.M(36.0f);
        String str = this.M;
        Paint paint = this.N;
        float measureText = paint.measureText(str) + M3;
        float M4 = pm.M(8.0f);
        float f3 = M2 / 2.0f;
        float V1 = pm.V1(pm.M(22.0f), pm.M(8.0f) + f3, f) + a;
        float f4 = measureText + M4;
        RectF rectF = this.K;
        rectF.set(M4, V1 - f3, f4, V1 + f3);
        float V12 = (1.0f - (e * 0.06f)) * pm.V1(0.7f, 1.0f, this.J);
        canvas.save();
        canvas.scale(V12, V12, rectF.left, rectF.centerY());
        boolean z2 = this.H;
        float f5 = this.J;
        if (z2) {
            f5 *= f5;
        }
        int q1 = eve.q1(0.12f * f5, u0);
        Paint paint2 = this.d;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        int M5 = pm.M(10.0f);
        ww1 ww1Var = this.b;
        boolean z3 = (ww1Var == null || (w69Var = ww1Var.a.l1) == null || !w69Var.g()) ? false : true;
        bi8 bi8Var = this.r;
        bi8Var.a(z3, true);
        bi8Var.a.setColor(u0);
        bi8Var.g = (int) (f5 * 255.0f);
        float f6 = M5 / 2.0f;
        bi8Var.setBounds((int) (rectF.left + pm.M(10.0f)), (int) (V1 - f6), ((int) (rectF.left + pm.M(10.0f))) + M5, (int) (f6 + V1));
        bi8Var.draw(canvas);
        paint.setColor(eve.q1(f5, u0));
        canvas.drawText(this.M, rectF.left + pm.M(26.0f), V1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f7 = (1.0f - f) * this.J;
        if (f7 > 0.0f) {
            float M6 = f4 + pm.M(12.0f);
            float width = getWidth() - pm.M(12.0f);
            float f8 = (-pm.M(6.0f)) * f;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f7));
            int i2 = eve.Fe;
            paint3.setColor(eve.q1(0.5f * f7, eve.u0(i2, aveVar)));
            canvas.drawText("Transcribing…", M6, pm.M(19.0f) + a + f8, paint3);
            float M7 = a + pm.M(28.0f) + f8;
            int u02 = eve.u0(i2, aveVar);
            int q12 = eve.q1(0.08f * f7, u02);
            Paint paint4 = this.e;
            paint4.setColor(q12);
            RectF rectF2 = pm.P;
            rectF2.set(M6, M7, width, pm.M(6.0f) + M7);
            canvas.drawRoundRect(rectF2, pm.M(3.0f), pm.M(3.0f), paint4);
            float f9 = width - M6;
            if (f9 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pm.M(90.0f), 0.0f, new int[]{0, eve.q1(0.14f, u02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float interpolation = (q33.j.getInterpolation((SystemClock.elapsedRealtime() % 1300) / 1300.0f) * (f9 + pm.M(90.0f))) + (M6 - pm.M(90.0f));
                Matrix matrix = this.w;
                matrix.setTranslate(interpolation, 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f7 * 255.0f));
                canvas.drawRoundRect(rectF2, pm.M(3.0f), pm.M(3.0f), paint5);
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
        setMeasuredDimension(getMeasuredWidth(), pm.M(44.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ww1 ww1Var;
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
        if (actionMasked == 1 && (ww1Var = this.b) != null) {
            ChatActivityEnterView chatActivityEnterView = ww1Var.a;
            w69 w69Var = chatActivityEnterView.l1;
            if (w69Var != null) {
                w69Var.setPlaying(!w69Var.g());
            }
            cxf cxfVar = chatActivityEnterView.V1;
            if (cxfVar != null) {
                cxfVar.invalidate();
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
