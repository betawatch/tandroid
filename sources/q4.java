// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeProvider;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.voip.FabBackgroundDrawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q4 extends View {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public float L;
    public final float M;
    public float N;
    public float O;
    public float P;
    public final Rect Q;
    public final Rect R;
    public ValueAnimator S;
    public ValueAnimator T;
    public p4 U;
    public boolean V;
    public rq9 W;
    public final FabBackgroundDrawable a;
    public final Paint a0;
    public final FabBackgroundDrawable b;
    public final a79 b0;
    public final Drawable c;
    public final Drawable c0;
    public final Drawable d;
    public final ir5 d0;
    public final StaticLayout e;
    public final Paint e0;
    public final StaticLayout f;
    public ValueAnimator f0;
    public final StaticLayout h;
    public final a61 n;
    public final a61 r;
    public n4 s;
    public final int w;
    public float x;
    public float y;

    public q4(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.n = new a61(this);
        this.r = new a61(this);
        this.H = true;
        this.I = true;
        this.Q = new Rect();
        this.R = new Rect();
        this.a0 = new Paint(1);
        Paint paint2 = new Paint(1);
        this.e0 = paint2;
        ir5 ir5Var = new ir5(pm.M(45.0f), pm.M(50.0f), pm.M(8.0f), 4);
        this.d0 = ir5Var;
        ir5Var.h = true;
        ir5Var.i = 0.0f;
        ir5Var.d = 0.0f;
        ir5Var.b(0.0d);
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.M = ViewConfiguration.get(activity).getScaledTouchSlop();
        int M = pm.M(60.0f);
        this.w = M;
        FabBackgroundDrawable fabBackgroundDrawable = new FabBackgroundDrawable();
        this.a = fabBackgroundDrawable;
        fabBackgroundDrawable.setColor(-12531895);
        FabBackgroundDrawable fabBackgroundDrawable2 = new FabBackgroundDrawable();
        this.b = fabBackgroundDrawable2;
        fabBackgroundDrawable2.setColor(-1041108);
        fabBackgroundDrawable2.setBounds(0, 0, M, M);
        fabBackgroundDrawable.setBounds(0, 0, M, M);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(pm.M(11.0f));
        textPaint.setColor(-1);
        String M0 = rf6.M0(2131754711, null);
        String M02 = rf6.M0(2131751526, null);
        String M03 = rf6.M0(2131745579, null);
        int measureText = (int) textPaint.measureText(M0);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e = new StaticLayout(M0, textPaint, measureText, alignment, 1.0f, 0.0f, false);
        this.f = new StaticLayout(M02, textPaint, (int) textPaint.measureText(M02), alignment, 1.0f, 0.0f, false);
        this.h = new StaticLayout(M03, textPaint, (int) textPaint.measureText(M03), alignment, 1.0f, 0.0f, false);
        this.c = activity.getDrawable(R.drawable.calls_decline).mutate();
        Drawable mutate = activity.getDrawable(R.drawable.ic_close_white).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        a79 a79Var = new a79(R.raw.call_accept, pm.M(48.0f), pm.M(48.0f), true, null);
        this.b0 = a79Var;
        a79Var.G(1);
        a79Var.L(90);
        a79Var.N(this);
        this.c0 = activity.getDrawable(R.drawable.calls_video).mutate();
        paint.setColor(-1);
        paint.setAlpha(20);
        rq9 g0 = ave.g0(pm.M(52.0f), 0, en2.p(-1, 76));
        this.W = g0;
        g0.setCallback(this);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.W.setState(getDrawableState());
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        n4 n4Var = this.s;
        if (n4Var != null) {
            return n4Var;
        }
        n4 n4Var2 = new n4(this, this);
        this.s = n4Var2;
        return n4Var2;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        rq9 rq9Var = this.W;
        if (rq9Var != null) {
            rq9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f0 = null;
            this.b0.stop();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        if (!this.V) {
            boolean z = this.H;
            float f2 = this.x;
            if (z) {
                float M = (pm.M(2.0f) * 0.04f) + f2;
                this.x = M;
                if (M > pm.M(4.0f)) {
                    this.x = pm.M(4.0f);
                    this.H = false;
                }
            } else {
                float M2 = f2 - (pm.M(2.0f) * 0.04f);
                this.x = M2;
                if (M2 < 0.0f) {
                    this.x = 0.0f;
                    this.H = true;
                }
            }
            boolean z2 = this.I;
            float f3 = this.y;
            if (z2) {
                float M3 = (pm.M(4.0f) * 0.03f) + f3;
                this.y = M3;
                if (M3 > pm.M(10.0f)) {
                    this.y = pm.M(10.0f);
                    this.I = false;
                }
            } else {
                float M4 = f3 - (pm.M(5.0f) * 0.03f);
                this.y = M4;
                if (M4 < pm.M(5.0f)) {
                    this.y = pm.M(5.0f);
                    this.I = true;
                }
            }
            invalidate();
        }
        this.y = (pm.M(8.0f) * 0.005f) + this.y;
        int measuredWidth = getMeasuredWidth();
        int i = this.w;
        int A = zo6.A(46.0f, measuredWidth, i);
        int M5 = pm.M(40.0f);
        int measuredWidth2 = getMeasuredWidth() - pm.M(46.0f);
        int M6 = pm.M(40.0f) + i;
        this.R.set(A, M5, measuredWidth2, M6);
        canvas.save();
        canvas.translate(0.0f, pm.M(40.0f));
        canvas.save();
        float a = this.r.a(0.1f);
        float f4 = i;
        float f5 = f4 / 2.0f;
        canvas.scale(a, a, r6.centerX(), r6.top + f5);
        canvas.translate(((this.O + getMeasuredWidth()) - pm.M(46.0f)) - f4, 0.0f);
        boolean z3 = this.V;
        FabBackgroundDrawable fabBackgroundDrawable = this.b;
        if (z3) {
            f = 2.0f;
            canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.a0, 31);
            fabBackgroundDrawable.draw(canvas);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable.getBitmap() != null) {
                    canvas.drawBitmap(bitmapDrawable.getBitmap(), (Rect) null, bitmapDrawable.getBounds(), this.e0);
                }
            }
            canvas.restore();
        } else {
            f = 2.0f;
            fabBackgroundDrawable.draw(canvas);
            this.c.draw(canvas);
        }
        canvas.save();
        StaticLayout staticLayout = this.f;
        canvas.translate(f5 - (staticLayout.getWidth() / f), pm.M(4.0f) + i);
        staticLayout.draw(canvas);
        canvas.restore();
        if (this.K) {
            this.W.setBounds(pm.M(4.0f), pm.M(4.0f), i - pm.M(4.0f), i - pm.M(4.0f));
            this.W.draw(canvas);
        }
        canvas.restore();
        int M7 = pm.M(46.0f);
        int M8 = pm.M(40.0f);
        int M9 = pm.M(46.0f) + i;
        int M10 = pm.M(40.0f) + i;
        this.Q.set(M7, M8, M9, M10);
        canvas.save();
        float a2 = this.n.a(0.1f);
        canvas.scale(a2, a2, r6.centerX(), r6.top + f5);
        canvas.translate(this.N + pm.M(46.0f), 0.0f);
        if (!this.V) {
            ir5 ir5Var = this.d0;
            ir5Var.c();
            float f6 = (int) f5;
            ir5Var.a(canvas, f6, f6, this);
        }
        this.a.draw(canvas);
        if (this.V) {
            canvas.save();
            StaticLayout staticLayout2 = this.h;
            canvas.translate(f5 - (staticLayout2.getWidth() / f), pm.M(4.0f) + i);
            staticLayout2.draw(canvas);
            canvas.restore();
        } else {
            canvas.save();
            StaticLayout staticLayout3 = this.e;
            canvas.translate(f5 - (staticLayout3.getWidth() / f), pm.M(4.0f) + i);
            staticLayout3.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(pm.M(6.0f), pm.M(6.0f));
        this.b0.draw(canvas);
        canvas.restore();
        if (!this.K) {
            this.W.setBounds(pm.M(4.0f), pm.M(4.0f), i - pm.M(4.0f), i - pm.M(4.0f));
            this.W.draw(canvas);
        }
        canvas.restore();
        canvas.restore();
        if (this.J) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        n4 n4Var = this.s;
        if (n4Var != null) {
            Rect rect = n4Var.c;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                for (int i = 0; i < n4Var.b; i++) {
                    q4 q4Var = n4Var.g;
                    if (i == 0) {
                        rect.set(q4Var.Q);
                    } else if (i == 1) {
                        rect.set(q4Var.R);
                    } else {
                        rect.setEmpty();
                    }
                    if (rect.contains(x, y)) {
                        if (i != n4Var.e) {
                            n4Var.e = i;
                            n4Var.a(i);
                        }
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 10 && n4Var.e != -1) {
                n4Var.e = -1;
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.w;
        this.P = (getMeasuredWidth() / 2.0f) - ((i3 / 2.0f) + pm.M(46.0f));
        int E = qp8.E(28.0f, i3, 2);
        this.c.setBounds(E, E, pm.M(28.0f) + E, pm.M(28.0f) + E);
        this.d.setBounds(E, E, pm.M(28.0f) + E, pm.M(28.0f) + E);
        float M = pm.M(3.0f);
        Paint paint = this.a0;
        paint.setStrokeWidth(M);
        paint.setColor(-1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r0 != 3) goto L54;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            int action = motionEvent.getAction();
            a61 a61Var = this.n;
            a61 a61Var2 = this.r;
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (this.J) {
                            return true;
                        }
                    }
                }
                float y = motionEvent.getY() - this.L;
                if (this.J) {
                    boolean z = this.K;
                    float f = this.M;
                    if (z) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N, 0.0f);
                        ofFloat.addUpdateListener(new m4(this, (byte) 0));
                        ofFloat.start();
                        this.S = ofFloat;
                        if (this.U != null && (Math.abs(y) < f || this.N > this.P * 0.8f)) {
                            ((m59) this.U).r0();
                        }
                    } else {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.O, 0.0f);
                        ofFloat2.addUpdateListener(new m4(this, (byte) 1));
                        ofFloat2.start();
                        this.T = ofFloat2;
                        if (this.U != null && (Math.abs(y) < f || (-this.O) > this.P * 0.8f)) {
                            ((m59) this.U).q0();
                        }
                    }
                }
                getParent().requestDisallowInterceptTouchEvent(false);
                this.J = false;
                a61Var2.c(false);
                a61Var.c(false);
                setPressed(false);
                return false;
            }
            motionEvent.getX();
            this.L = motionEvent.getY();
            if (this.S == null && this.R.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.W = ave.g0(pm.M(52.0f), 0, this.V ? ave.v0(null, ave.c6, false) : -51130);
                this.J = true;
                this.K = true;
                a61Var2.c(true);
                a61Var.c(false);
                setPressed(true);
                invalidate();
                return true;
            }
            if (this.T == null && this.Q.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.W = ave.g0(pm.M(52.0f), 0, -11677354);
                this.J = true;
                this.K = false;
                a61Var2.c(false);
                a61Var.c(true);
                setPressed(true);
                ValueAnimator valueAnimator = this.T;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                invalidate();
                return true;
            }
        }
        return false;
    }

    public void setListener(p4 p4Var) {
        this.U = p4Var;
    }

    public void setRetryMod(boolean z) {
        this.V = z;
        FabBackgroundDrawable fabBackgroundDrawable = this.b;
        if (z) {
            fabBackgroundDrawable.setColor(-1);
            return;
        }
        this.b0.start();
        ir5 ir5Var = this.d0;
        if (!ir5Var.e) {
            invalidate();
        }
        ir5Var.e = true;
        fabBackgroundDrawable.setColor(-1041108);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 60, 0, 0, 60, 0, 0, 0, 0);
        this.f0 = ofInt;
        ofInt.addUpdateListener(new m4(this, (byte) 2));
        this.f0.setDuration(1500L);
        this.f0.setRepeatMode(1);
        this.f0.setRepeatCount(-1);
        this.f0.start();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.W == drawable || super.verifyDrawable(drawable);
    }
}
