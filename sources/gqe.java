// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gqe extends FrameLayout {
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public boolean V;
    public boolean W;
    public float a;
    public int a0;
    public float b;
    public float b0;
    public float c;
    public float c0;
    public float d;
    public float d0;
    public boolean e;
    public float e0;
    public int f;
    public boolean f0;
    public boolean g0;
    public int h;
    public ValueAnimator h0;
    public final ug0 i0;
    public ValueAnimator j0;
    public final yrb k0;
    public View.OnClickListener l0;
    public fqe m0;
    public WindowInsets n;
    public long n0;
    public final float r;
    final Path s;
    public final RectF w;
    public final Paint x;
    public final Drawable y;

    public gqe(Activity activity) {
        super(activity);
        this.s = new Path();
        this.w = new RectF();
        new Paint(1);
        Paint paint = new Paint(1);
        this.x = paint;
        this.H = -1.0f;
        this.I = -1.0f;
        this.N = 0.0f;
        this.O = 0.0f;
        this.U = -1.0f;
        this.V = true;
        this.i0 = new ug0(this, (byte) 16);
        this.k0 = new yrb(this, (byte) 23);
        this.r = ViewConfiguration.get(activity).getScaledTouchSlop();
        setOutlineProvider(new yn0(this, (byte) 9));
        setClipToOutline(true);
        paint.setColor(gr2.p(-16777216, e38.m1));
        this.y = activity.getDrawable(R.drawable.calls_mute_mini);
    }

    public final void a() {
        f();
        float f = this.b0;
        if (f < 0.0f || this.S) {
            return;
        }
        e(f, this.c0, getMeasuredWidth(), getMeasuredHeight(), true);
        this.b0 = -1.0f;
        this.c0 = -1.0f;
    }

    public final void b() {
        if (getMeasuredWidth() <= 0 || this.H >= 0.0f) {
            this.b0 = -1.0f;
            this.c0 = -1.0f;
            return;
        }
        Object parent = getParent();
        if (parent == null) {
            return;
        }
        float systemWindowInsetTop = this.n == null ? 0.0f : r2.getSystemWindowInsetTop() + this.L;
        float systemWindowInsetBottom = this.n == null ? 0.0f : r3.getSystemWindowInsetBottom() + this.M;
        View view = (View) parent;
        this.b0 = (getTranslationX() - this.J) / (((view.getMeasuredWidth() - this.J) - this.K) - getMeasuredWidth());
        this.c0 = (getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - getMeasuredHeight());
        this.b0 = Math.max(0.0f, Math.min(1.0f, this.b0));
        this.c0 = Math.max(0.0f, Math.min(1.0f, this.c0));
    }

    public final void c(boolean z, boolean z2) {
        gqe gqeVar;
        gqe gqeVar2;
        if (getMeasuredWidth() <= 0 || getVisibility() != 0) {
            z2 = false;
        }
        if (!z2) {
            if (this.Q != z) {
                this.Q = z;
                this.R = z;
                this.N = z ? 1.0f : 0.0f;
                requestLayout();
                invalidateOutline();
                return;
            }
            return;
        }
        if (this.S) {
            this.R = z;
            return;
        }
        boolean z3 = this.Q;
        if (!z) {
            gqeVar = this;
            if (z3) {
                gqeVar.R = z;
                float translationX = gqeVar.getTranslationX();
                float translationY = gqeVar.getTranslationY();
                gqeVar.f();
                gqeVar.Q = false;
                gqeVar.S = true;
                gqeVar.requestLayout();
                gqeVar.animate().setListener(null).cancel();
                gqeVar.getViewTreeObserver().addOnPreDrawListener(new eqe(gqeVar, translationX, translationY));
                return;
            }
            r0 = 0.0f;
        } else {
            if (!z3) {
                this.Q = true;
                this.R = z;
                f();
                float f = this.H;
                if (f >= 0.0f) {
                    gqeVar2 = this;
                    gqeVar2.e(f, this.I, (int) (getMeasuredWidth() * 0.23f), (int) (getMeasuredHeight() * 0.23f), false);
                } else {
                    gqeVar2 = this;
                }
                gqeVar2.Q = false;
                gqeVar2.S = true;
                float translationX2 = gqeVar2.getTranslationX();
                float translationY2 = gqeVar2.getTranslationY();
                gqeVar2.setTranslationX(0.0f);
                gqeVar2.setTranslationY(0.0f);
                gqeVar2.invalidate();
                ValueAnimator valueAnimator = gqeVar2.h0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(gqeVar2.N, 1.0f);
                gqeVar2.h0 = ofFloat;
                ofFloat.addUpdateListener(gqeVar2.i0);
                gqeVar2.h0.setDuration(300L);
                gqeVar2.h0.start();
                gqeVar2.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = gqeVar2.animate().scaleX(0.23f).scaleY(0.23f).translationX(translationX2 - ((gqeVar2.getMeasuredWidth() - (gqeVar2.getMeasuredWidth() * 0.23f)) / 2.0f)).translationY(translationY2 - ((gqeVar2.getMeasuredHeight() - (gqeVar2.getMeasuredHeight() * 0.23f)) / 2.0f)).alpha(1.0f).setStartDelay(0L).setDuration(300L);
                d93 d93Var = d93.f;
                duration.setInterpolator(d93Var).setListener(new zf4(gqeVar2, translationX2, translationY2, (byte) 1)).setInterpolator(d93Var).start();
                return;
            }
            gqeVar = this;
        }
        gqeVar.N = r0;
        gqeVar.Q = z;
        gqeVar.R = z;
        gqeVar.requestLayout();
    }

    public final void d(float f, float f2) {
        Object parent = getParent();
        if (this.Q && parent != null && ((View) parent).getMeasuredWidth() <= 0 && getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
            e(f, f2, getMeasuredWidth(), getMeasuredHeight(), true);
        } else {
            this.H = f;
            this.I = f2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gqe gqeVar;
        if (this.d0 >= 0.0f) {
            if (!this.g0) {
                animate().setListener(null).cancel();
            }
            setTranslationX(this.d0);
            setTranslationY(this.e0);
            if (!this.g0) {
                setScaleX(1.0f);
                setScaleY(1.0f);
                setAlpha(1.0f);
            }
            this.d0 = -1.0f;
            this.e0 = -1.0f;
        }
        if (this.H < 0.0f || !this.Q || getMeasuredWidth() <= 0) {
            gqeVar = this;
        } else {
            gqeVar = this;
            gqeVar.e(this.H, this.I, getMeasuredWidth(), getMeasuredHeight(), false);
            gqeVar.H = -1.0f;
            gqeVar.I = -1.0f;
        }
        super.dispatchDraw(canvas);
        if (!gqeVar.S) {
            boolean z = gqeVar.Q;
            boolean z2 = gqeVar.R;
            if (z != z2) {
                gqeVar.c(z2, true);
            }
        }
        int measuredWidth = gqeVar.getMeasuredWidth() >> 1;
        int measuredHeight = gqeVar.getMeasuredHeight() - ((int) ((an.M(18.0f) * 1.0f) / gqeVar.getScaleY()));
        canvas.save();
        float f = measuredWidth;
        float f2 = measuredHeight;
        canvas.scale((1.0f / gqeVar.getScaleX()) * gqeVar.N * gqeVar.O, (1.0f / gqeVar.getScaleY()) * gqeVar.N * gqeVar.O, f, f2);
        canvas.drawCircle(f, f2, an.M(14.0f), gqeVar.x);
        Drawable drawable = gqeVar.y;
        drawable.setBounds(xr1.z(2, measuredWidth, drawable), xr1.y(2, measuredHeight, drawable), xr1.w(2, measuredWidth, drawable), xr1.j(2, measuredHeight, drawable));
        drawable.draw(canvas);
        canvas.restore();
        if (gqeVar.S) {
            gqeVar.invalidate();
        }
    }

    public final void e(float f, float f2, int i, int i2, boolean z) {
        Object parent = getParent();
        if (parent == null || !this.Q || this.S || !this.V) {
            return;
        }
        float systemWindowInsetTop = this.n == null ? 0.0f : r1.getSystemWindowInsetTop() + this.L;
        float systemWindowInsetBottom = this.n != null ? r3.getSystemWindowInsetBottom() + this.M : 0.0f;
        View view = (View) parent;
        float z2 = kl4.z((view.getMeasuredWidth() - this.J) - this.K, i, f, this.J);
        float z3 = kl4.z((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop, i2, f2, systemWindowInsetTop);
        if (z) {
            animate().setListener(null).cancel();
            animate().scaleX(1.0f).scaleY(1.0f).translationX(z2).translationY(z3).alpha(1.0f).setStartDelay(this.P ? 0L : 150L).setDuration(150L).setInterpolator(d93.f).start();
            return;
        }
        if (!this.W) {
            animate().setListener(null).cancel();
            setScaleX(1.0f);
            setScaleY(1.0f);
            animate().alpha(1.0f).setDuration(150L).start();
        }
        setTranslationX(z2);
        setTranslationY(z3);
    }

    public final void f() {
        this.J = an.M(16.0f);
        this.K = an.M(16.0f);
        this.L = this.P ? an.M(60.0f) : an.M(16.0f);
        this.M = an.M(this.P ? 100.0f : 16.0f) + this.a0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.T = false;
        if (this.Q) {
            size = (int) (size * 0.23f);
            size2 = (int) (size2 * 0.23f);
            this.T = true;
        } else if (!this.f0) {
            setTranslationX(0.0f);
            setTranslationY(0.0f);
        }
        fqe fqeVar = this.m0;
        if (fqeVar != null) {
            ((iqe) fqeVar).b.h0.d(this.T, this.N);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        if (getMeasuredHeight() != this.f && getMeasuredWidth() != this.h) {
            this.s.reset();
            float measuredWidth = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight();
            RectF rectF = this.w;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            this.s.addRoundRect(rectF, an.M(4.0f), an.M(4.0f), Path.Direction.CW);
            this.s.toggleInverseFillType();
        }
        this.f = getMeasuredHeight();
        this.h = getMeasuredWidth();
        f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        if (r1 != 3) goto L62;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent = getParent();
        if (!this.Q || this.S || !this.V) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x = (getX() + motionEvent.getX()) - this.a;
                    float y = (getY() + motionEvent.getY()) - this.b;
                    if (!this.e) {
                        float f = (y * y) + (x * x);
                        float f2 = this.r;
                        if (f > f2 * f2) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            this.e = true;
                            this.a = getX() + motionEvent.getX();
                            this.b = getY() + motionEvent.getY();
                            this.c = getTranslationX();
                            this.d = getTranslationY();
                            x = 0.0f;
                            y = 0.0f;
                        }
                    }
                    if (this.e) {
                        setTranslationX(this.c + x);
                        setTranslationY(this.d + y);
                        return true;
                    }
                }
            }
            if (parent != null && this.Q && !this.S) {
                parent.requestDisallowInterceptTouchEvent(false);
                animate().setListener(null).cancel();
                ViewPropertyAnimator startDelay = animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setStartDelay(0L);
                if (this.l0 != null && !this.e && System.currentTimeMillis() - this.n0 < 200) {
                    this.l0.onClick(this);
                }
                int measuredWidth = ((View) getParent()).getMeasuredWidth();
                int measuredHeight = ((View) getParent()).getMeasuredHeight();
                float f3 = this.L;
                float f4 = this.M;
                if (this.n != null) {
                    f3 += r5.getSystemWindowInsetTop();
                    f4 += this.n.getSystemWindowInsetBottom();
                }
                float x2 = getX();
                float f5 = this.J;
                if (x2 < f5) {
                    startDelay.translationX(f5);
                } else if (getX() + getMeasuredWidth() > measuredWidth - this.K) {
                    startDelay.translationX((measuredWidth - getMeasuredWidth()) - this.K);
                }
                if (getY() < f3) {
                    startDelay.translationY(f3);
                } else if (getY() + getMeasuredHeight() > measuredHeight - f4) {
                    startDelay.translationY((measuredHeight - getMeasuredHeight()) - f4);
                }
                startDelay.setDuration(150L).setInterpolator(d93.f).start();
            }
            this.e = false;
            return true;
        }
        if (this.Q && !this.S) {
            this.n0 = System.currentTimeMillis();
            this.a = getX() + motionEvent.getX();
            this.b = getY() + motionEvent.getY();
            animate().setListener(null).cancel();
            animate().scaleY(1.05f).scaleX(1.05f).alpha(1.0f).setStartDelay(0L).start();
        }
        return true;
    }

    public void setCornerRadius(float f) {
        this.U = f;
        invalidateOutline();
    }

    public void setDelegate(fqe fqeVar) {
        this.m0 = fqeVar;
    }

    public void setInsets(WindowInsets windowInsets) {
        this.n = windowInsets;
    }

    public void setIsActive(boolean z) {
        this.V = z;
    }

    public void setOnTapListener(View.OnClickListener onClickListener) {
        this.l0 = onClickListener;
    }

    public void setRelativePosition(gqe gqeVar) {
        Object parent = getParent();
        if (parent == null) {
            return;
        }
        float systemWindowInsetTop = this.n == null ? 0.0f : r1.getSystemWindowInsetTop() + this.L;
        View view = (View) parent;
        d(Math.min(1.0f, Math.max(0.0f, (gqeVar.getTranslationX() - this.J) / (((view.getMeasuredWidth() - this.J) - this.K) - gqeVar.getMeasuredWidth()))), Math.min(1.0f, Math.max(0.0f, (gqeVar.getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - (this.n == null ? 0.0f : r3.getSystemWindowInsetBottom() + this.M)) - systemWindowInsetTop) - gqeVar.getMeasuredHeight()))));
    }

    public void setUiVisible(boolean z) {
        if (getParent() == null) {
            this.P = z;
        } else {
            this.P = z;
        }
    }
}
