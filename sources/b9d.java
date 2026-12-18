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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b9d extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public final RectF K;
    public boolean L;
    public String M;
    public final TextPaint N;
    public final f6c a;
    public final mz1 b;
    public final n7 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final TextPaint h;
    public final jo n;
    public final zu8 r;
    public LinearGradient s;
    public final Matrix w;
    public final hn x;
    public final hn y;

    public b9d(Context context, f6c f6cVar, mz1 mz1Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.w = new Matrix();
        i83 i83Var = i83.h;
        this.x = new hn(this, 0L, 420L, i83Var);
        this.y = new hn(this, 0L, 200L, i83Var);
        this.I = -1.0f;
        this.J = 1.0f;
        this.K = new RectF();
        this.M = "0:01";
        this.N = new TextPaint(1);
        this.a = f6cVar;
        this.b = mz1Var;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        jo joVar = new jo(false, false, false);
        this.n = joVar;
        joVar.n(0.35f, 260L, i83Var);
        joVar.setCallback(this);
        joVar.w(cm.M(14.0f));
        joVar.x(cm.q1("fonts/rmedium.ttf"));
        joVar.N = cm.q.x;
        zu8 zu8Var = new zu8(10);
        this.r = zu8Var;
        zu8Var.f = this;
        zu8Var.setCallback(this);
        zu8Var.h = 260.0f;
        textPaint.setTextSize(cm.M(15.0f));
        n7 n7Var = new n7((byte) 11, context, this);
        this.c = n7Var;
        n7Var.setBackground(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setTextSize(1, hwa.S0);
        n7Var.setMaxLines(6);
        n7Var.setGravity(51);
        n7Var.setImeOptions(TLObject.FLAG_28);
        n7Var.setInputType(147457);
        n7Var.setCursorSize(cm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setHint("Nothing recognised — type here");
        n7Var.setVisibility(8);
        n7Var.setAlpha(0.0f);
        addView(n7Var, zdf.d(-1, -2.0f, 51, 10.0f, 40.0f, 6.0f, 11.0f));
        int u0 = j6c.u0(j6c.Je, f6cVar);
        int i = j6c.Fe;
        n7Var.setTextColor(j6c.u0(i, f6cVar));
        n7Var.setHintTextColor(j6c.u0(j6c.Ge, f6cVar));
        n7Var.setCursorColor(u0);
        n7Var.setHandlesColor(u0);
        n7Var.setHighlightColor(j6c.p1(0.25f, u0));
        textPaint.setColor(j6c.p1(0.5f, j6c.u0(i, f6cVar)));
        this.s = null;
        invalidate();
        setMinimumHeight(cm.M(44.0f));
    }

    public final float a() {
        mz1 mz1Var = this.b;
        if (mz1Var != null) {
            ChatActivityEnterView chatActivityEnterView = mz1Var.a;
            float f = ChatActivityEnterView.j9;
            float g1 = chatActivityEnterView.g1(this);
            if (!Float.isNaN(g1)) {
                return g1;
            }
        }
        if (this.I <= 0.0f) {
            return 0.0f;
        }
        return getHeight() - this.I;
    }

    public final boolean b(MotionEvent motionEvent) {
        RectF rectF = cm.P;
        rectF.set(this.K);
        rectF.inset(-cm.M(6.0f), -cm.M(8.0f));
        return rectF.contains(motionEvent.getX(), motionEvent.getY());
    }

    public final void c(int i) {
        this.M = cm.h0(Math.max(1, i), false, false);
        float M = cm.M(14.0f);
        TextPaint textPaint = this.N;
        textPaint.setTextSize(M);
        textPaint.setTypeface(cm.q1("fonts/rmedium.ttf"));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vl9 vl9Var;
        int i = j6c.Je;
        f6c f6cVar = this.a;
        int u0 = j6c.u0(i, f6cVar);
        hn hnVar = this.x;
        hnVar.getClass();
        float e = hnVar.e(false, 0.0f);
        float a = a();
        float d = this.y.d(this.L);
        n7 n7Var = this.c;
        n7Var.setTranslationY(a);
        float M = n7Var.getVisibility() == 0 ? cm.M(11.0f) + n7Var.getBottom() : cm.M(44.0f);
        float max = M > ((float) (cm.M(44.0f) + 1)) ? Math.max(0.0f, Math.min(1.0f, ((getHeight() - a) - cm.M(44.0f)) / (M - cm.M(44.0f)))) : 1.0f;
        boolean z = this.H;
        float f = this.J;
        if (z) {
            f *= f * f;
        }
        n7Var.setAlpha(Math.min(e, max * max) * f);
        float M2 = cm.M(26.0f);
        float M3 = cm.M(36.0f);
        String str = this.M;
        Paint paint = this.N;
        float measureText = paint.measureText(str) + M3;
        float M4 = cm.M(8.0f);
        float f2 = M2 / 2.0f;
        float U1 = cm.U1(cm.M(22.0f), cm.M(8.0f) + f2, e) + a;
        float f3 = measureText + M4;
        RectF rectF = this.K;
        rectF.set(M4, U1 - f2, f3, U1 + f2);
        float U12 = (1.0f - (d * 0.06f)) * cm.U1(0.7f, 1.0f, this.J);
        canvas.save();
        canvas.scale(U12, U12, rectF.left, rectF.centerY());
        boolean z2 = this.H;
        float f4 = this.J;
        if (z2) {
            f4 *= f4;
        }
        int p1 = j6c.p1(0.12f * f4, u0);
        Paint paint2 = this.d;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f2, f2, paint2);
        int M5 = cm.M(10.0f);
        mz1 mz1Var = this.b;
        boolean z3 = (mz1Var == null || (vl9Var = mz1Var.a.l1) == null || !vl9Var.g()) ? false : true;
        zu8 zu8Var = this.r;
        zu8Var.a(z3, true);
        zu8Var.a.setColor(u0);
        zu8Var.g = (int) (f4 * 255.0f);
        float f5 = M5 / 2.0f;
        zu8Var.setBounds((int) (rectF.left + cm.M(10.0f)), (int) (U1 - f5), ((int) (rectF.left + cm.M(10.0f))) + M5, (int) (f5 + U1));
        zu8Var.draw(canvas);
        paint.setColor(j6c.p1(f4, u0));
        canvas.drawText(this.M, rectF.left + cm.M(26.0f), U1 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restore();
        float f6 = (1.0f - e) * this.J;
        if (f6 > 0.0f) {
            float M6 = f3 + cm.M(12.0f);
            float width = getWidth() - cm.M(12.0f);
            float f7 = (-cm.M(6.0f)) * e;
            Paint paint3 = this.h;
            paint3.setAlpha((int) (127.5f * f6));
            int i2 = j6c.Fe;
            paint3.setColor(j6c.p1(0.5f * f6, j6c.u0(i2, f6cVar)));
            canvas.drawText("Transcribing…", M6, cm.M(19.0f) + a + f7, paint3);
            float M7 = a + cm.M(28.0f) + f7;
            int u02 = j6c.u0(i2, f6cVar);
            int p12 = j6c.p1(0.08f * f6, u02);
            Paint paint4 = this.e;
            paint4.setColor(p12);
            RectF rectF2 = cm.P;
            rectF2.set(M6, M7, width, cm.M(6.0f) + M7);
            canvas.drawRoundRect(rectF2, cm.M(3.0f), cm.M(3.0f), paint4);
            float f8 = width - M6;
            if (f8 > 0.0f) {
                LinearGradient linearGradient = this.s;
                Paint paint5 = this.f;
                if (linearGradient == null) {
                    LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, cm.M(90.0f), 0.0f, new int[]{0, j6c.p1(0.14f, u02), 0}, (float[]) null, Shader.TileMode.CLAMP);
                    this.s = linearGradient2;
                    paint5.setShader(linearGradient2);
                }
                float interpolation = (i83.j.getInterpolation((SystemClock.elapsedRealtime() % 1300) / 1300.0f) * (f8 + cm.M(90.0f))) + (M6 - cm.M(90.0f));
                Matrix matrix = this.w;
                matrix.setTranslate(interpolation, 0.0f);
                this.s.setLocalMatrix(matrix);
                paint5.setAlpha((int) (f6 * 255.0f));
                canvas.drawRoundRect(rectF2, cm.M(3.0f), cm.M(3.0f), paint5);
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
        setMeasuredDimension(getMeasuredWidth(), cm.M(44.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mz1 mz1Var;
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
        if (actionMasked == 1 && (mz1Var = this.b) != null) {
            ChatActivityEnterView chatActivityEnterView = mz1Var.a;
            vl9 vl9Var = chatActivityEnterView.l1;
            if (vl9Var != null) {
                vl9Var.setPlaying(!vl9Var.g());
            }
            b9d b9dVar = chatActivityEnterView.V1;
            if (b9dVar != null) {
                b9dVar.invalidate();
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
