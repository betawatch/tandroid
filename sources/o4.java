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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o4 extends View {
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
    public n4 U;
    public boolean V;
    public e4a W;
    public final FabBackgroundDrawable a;
    public final Paint a0;
    public final FabBackgroundDrawable b;
    public final qj9 b0;
    public final Drawable c;
    public final Drawable c0;
    public final Drawable d;
    public final f06 d0;
    public final StaticLayout e;
    public final Paint e0;
    public final StaticLayout f;
    public ValueAnimator f0;
    public final StaticLayout h;
    public final p71 n;
    public final p71 r;
    public l4 s;
    public final int w;
    public float x;
    public float y;

    public o4(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.n = new p71(this);
        this.r = new p71(this);
        this.H = true;
        this.I = true;
        this.Q = new Rect();
        this.R = new Rect();
        this.a0 = new Paint(1);
        Paint paint2 = new Paint(1);
        this.e0 = paint2;
        f06 f06Var = new f06(an.M(45.0f), an.M(50.0f), an.M(8.0f), 4);
        this.d0 = f06Var;
        f06Var.h = true;
        f06Var.i = 0.0f;
        f06Var.d = 0.0f;
        f06Var.b(0.0d);
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.M = ViewConfiguration.get(activity).getScaledTouchSlop();
        int M = an.M(60.0f);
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
        textPaint.setTextSize(an.M(11.0f));
        textPaint.setColor(-1);
        String M0 = qo6.M0(2131754711, null);
        String M02 = qo6.M0(2131751526, null);
        String M03 = qo6.M0(2131745612, null);
        int measureText = (int) textPaint.measureText(M0);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e = new StaticLayout(M0, textPaint, measureText, alignment, 1.0f, 0.0f, false);
        this.f = new StaticLayout(M02, textPaint, (int) textPaint.measureText(M02), alignment, 1.0f, 0.0f, false);
        this.h = new StaticLayout(M03, textPaint, (int) textPaint.measureText(M03), alignment, 1.0f, 0.0f, false);
        this.c = activity.getDrawable(R.drawable.calls_decline).mutate();
        Drawable mutate = activity.getDrawable(R.drawable.ic_close_white).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        qj9 qj9Var = new qj9(R.raw.call_accept, an.M(48.0f), an.M(48.0f), true, null);
        this.b0 = qj9Var;
        qj9Var.G(1);
        qj9Var.L(90);
        qj9Var.N(this);
        this.c0 = activity.getDrawable(R.drawable.calls_video).mutate();
        paint.setColor(-1);
        paint.setAlpha(20);
        e4a g0 = ord.g0(an.M(52.0f), 0, gr2.p(-1, 76));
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
        l4 l4Var = this.s;
        if (l4Var != null) {
            return l4Var;
        }
        l4 l4Var2 = new l4(this, this);
        this.s = l4Var2;
        return l4Var2;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        e4a e4aVar = this.W;
        if (e4aVar != null) {
            e4aVar.jumpToCurrentState();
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
                float M = (an.M(2.0f) * 0.04f) + f2;
                this.x = M;
                if (M > an.M(4.0f)) {
                    this.x = an.M(4.0f);
                    this.H = false;
                }
            } else {
                float M2 = f2 - (an.M(2.0f) * 0.04f);
                this.x = M2;
                if (M2 < 0.0f) {
                    this.x = 0.0f;
                    this.H = true;
                }
            }
            boolean z2 = this.I;
            float f3 = this.y;
            if (z2) {
                float M3 = (an.M(4.0f) * 0.03f) + f3;
                this.y = M3;
                if (M3 > an.M(10.0f)) {
                    this.y = an.M(10.0f);
                    this.I = false;
                }
            } else {
                float M4 = f3 - (an.M(5.0f) * 0.03f);
                this.y = M4;
                if (M4 < an.M(5.0f)) {
                    this.y = an.M(5.0f);
                    this.I = true;
                }
            }
            invalidate();
        }
        this.y = (an.M(8.0f) * 0.005f) + this.y;
        int measuredWidth = getMeasuredWidth();
        int i = this.w;
        int z3 = qz6.z(46.0f, measuredWidth, i);
        int M5 = an.M(40.0f);
        int measuredWidth2 = getMeasuredWidth() - an.M(46.0f);
        int M6 = an.M(40.0f) + i;
        this.R.set(z3, M5, measuredWidth2, M6);
        canvas.save();
        canvas.translate(0.0f, an.M(40.0f));
        canvas.save();
        float a = this.r.a(0.1f);
        float f4 = i;
        float f5 = f4 / 2.0f;
        canvas.scale(a, a, r6.centerX(), r6.top + f5);
        canvas.translate(((this.O + getMeasuredWidth()) - an.M(46.0f)) - f4, 0.0f);
        boolean z4 = this.V;
        FabBackgroundDrawable fabBackgroundDrawable = this.b;
        if (z4) {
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
        canvas.translate(f5 - (staticLayout.getWidth() / f), an.M(4.0f) + i);
        staticLayout.draw(canvas);
        canvas.restore();
        if (this.K) {
            this.W.setBounds(an.M(4.0f), an.M(4.0f), i - an.M(4.0f), i - an.M(4.0f));
            this.W.draw(canvas);
        }
        canvas.restore();
        int M7 = an.M(46.0f);
        int M8 = an.M(40.0f);
        int M9 = an.M(46.0f) + i;
        int M10 = an.M(40.0f) + i;
        this.Q.set(M7, M8, M9, M10);
        canvas.save();
        float a2 = this.n.a(0.1f);
        canvas.scale(a2, a2, r6.centerX(), r6.top + f5);
        canvas.translate(this.N + an.M(46.0f), 0.0f);
        if (!this.V) {
            f06 f06Var = this.d0;
            f06Var.c();
            float f6 = (int) f5;
            f06Var.a(canvas, f6, f6, this);
        }
        this.a.draw(canvas);
        if (this.V) {
            canvas.save();
            StaticLayout staticLayout2 = this.h;
            canvas.translate(f5 - (staticLayout2.getWidth() / f), an.M(4.0f) + i);
            staticLayout2.draw(canvas);
            canvas.restore();
        } else {
            canvas.save();
            StaticLayout staticLayout3 = this.e;
            canvas.translate(f5 - (staticLayout3.getWidth() / f), an.M(4.0f) + i);
            staticLayout3.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(an.M(6.0f), an.M(6.0f));
        this.b0.draw(canvas);
        canvas.restore();
        if (!this.K) {
            this.W.setBounds(an.M(4.0f), an.M(4.0f), i - an.M(4.0f), i - an.M(4.0f));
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
        l4 l4Var = this.s;
        if (l4Var != null) {
            Rect rect = l4Var.c;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                for (int i = 0; i < l4Var.b; i++) {
                    o4 o4Var = l4Var.g;
                    if (i == 0) {
                        rect.set(o4Var.Q);
                    } else if (i == 1) {
                        rect.set(o4Var.R);
                    } else {
                        rect.setEmpty();
                    }
                    if (rect.contains(x, y)) {
                        if (i != l4Var.e) {
                            l4Var.e = i;
                            l4Var.a(i);
                        }
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 10 && l4Var.e != -1) {
                l4Var.e = -1;
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.w;
        this.P = (getMeasuredWidth() / 2.0f) - ((i3 / 2.0f) + an.M(46.0f));
        int E = g19.E(28.0f, i3, 2);
        this.c.setBounds(E, E, an.M(28.0f) + E, an.M(28.0f) + E);
        this.d.setBounds(E, E, an.M(28.0f) + E, an.M(28.0f) + E);
        float M = an.M(3.0f);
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
            p71 p71Var = this.n;
            p71 p71Var2 = this.r;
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
                        ofFloat.addUpdateListener(new k4(this, (byte) 0));
                        ofFloat.start();
                        this.S = ofFloat;
                        if (this.U != null && (Math.abs(y) < f || this.N > this.P * 0.8f)) {
                            ((wqe) this.U).b();
                        }
                    } else {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.O, 0.0f);
                        ofFloat2.addUpdateListener(new k4(this, (byte) 1));
                        ofFloat2.start();
                        this.T = ofFloat2;
                        if (this.U != null && (Math.abs(y) < f || (-this.O) > this.P * 0.8f)) {
                            ((wqe) this.U).a();
                        }
                    }
                }
                getParent().requestDisallowInterceptTouchEvent(false);
                this.J = false;
                p71Var2.c(false);
                p71Var.c(false);
                setPressed(false);
                return false;
            }
            motionEvent.getX();
            this.L = motionEvent.getY();
            if (this.S == null && this.R.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.W = ord.g0(an.M(52.0f), 0, this.V ? ord.v0(null, ord.c6, false) : -51130);
                this.J = true;
                this.K = true;
                p71Var2.c(true);
                p71Var.c(false);
                setPressed(true);
                invalidate();
                return true;
            }
            if (this.T == null && this.Q.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.W = ord.g0(an.M(52.0f), 0, -11677354);
                this.J = true;
                this.K = false;
                p71Var2.c(false);
                p71Var.c(true);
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

    public void setListener(n4 n4Var) {
        this.U = n4Var;
    }

    public void setRetryMod(boolean z) {
        this.V = z;
        FabBackgroundDrawable fabBackgroundDrawable = this.b;
        if (z) {
            fabBackgroundDrawable.setColor(-1);
            return;
        }
        this.b0.start();
        f06 f06Var = this.d0;
        if (!f06Var.e) {
            invalidate();
        }
        f06Var.e = true;
        fabBackgroundDrawable.setColor(-1041108);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 60, 0, 0, 60, 0, 0, 0, 0);
        this.f0 = ofInt;
        ofInt.addUpdateListener(new k4(this, (byte) 2));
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
