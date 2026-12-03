// default package

import android.animation.ValueAnimator;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.view.Display;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mw9 extends FrameLayout {
    public float E;
    public int F;
    public boolean G;
    public boolean H;
    public int I;
    public float J;
    public final Paint K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public final /* synthetic */ nw9 P;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final lw9 s;
    public final int w;
    public final int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw9(nw9 nw9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.P = nw9Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new lw9(this, (byte) 1);
        this.K = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, uv9 uv9Var) {
        float max = Math.max(-f(), f);
        b();
        nw9 nw9Var = this.P;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(nw9Var.i0 + nw9Var.j0, max);
        nw9Var.k0 = ofFloat;
        ofFloat.setDuration(j);
        nw9Var.k0.setInterpolator(j63.h);
        nw9Var.k0.addUpdateListener(new o89(this, (byte) 11));
        nw9Var.k0.addListener(new cx(this, uv9Var, (byte) 10));
        nw9Var.k0.start();
    }

    public final void b() {
        nw9 nw9Var = this.P;
        mva mvaVar = nw9Var.l0;
        if (mvaVar != null) {
            nw9Var.l0 = null;
            mvaVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = nw9Var.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            nw9Var.k0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        nw9 nw9Var = this.P;
        if (nw9Var.T && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.E;
        if (Math.abs(rawY) <= this.h || Math.abs(rawY) <= Math.abs(motionEvent.getX() - this.y)) {
            return 0;
        }
        return nw9Var.T ? 2 : 1;
    }

    public final void d(Canvas canvas) {
        nw9 nw9Var = this.P;
        float f = nw9Var.U;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, nw9Var.R.b)) * nw9Var.g0;
            float width = getWidth();
            float height = getHeight() + nw9Var.g0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, width, height);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((nw9Var.z0 != 0 || nw9Var.A0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = nw9Var.j0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(ol.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, nw9Var.z0 | (-16777216), nw9Var.A0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(nw9Var.z0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(lo2.o(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kw9 kw9Var;
        nw9 nw9Var = this.P;
        mw9 mw9Var = nw9Var.f;
        if (Build.VERSION.SDK_INT >= 31 && (kw9Var = nw9Var.s) != null && mw9Var != null) {
            kw9Var.a(mw9Var.getWidth(), mw9Var.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        this.F = 0;
        nw9 nw9Var = this.P;
        TextureView textureView = nw9Var.n;
        int height = textureView.getHeight();
        if (!nw9Var.g() || height <= 0 || nw9Var.c0 <= nw9Var.b0) {
            textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(j63.f).start();
            nw9Var.j();
            return;
        }
        float scaleX = textureView.getScaleX();
        float f = height;
        float f2 = f * scaleX;
        boolean z = Math.abs(f2 - nw9Var.c0) < Math.abs(f2 - nw9Var.b0);
        float f3 = (z ? nw9Var.c0 : nw9Var.b0) / f;
        float width = textureView.getWidth() / 2.0f;
        float f4 = f / 2.0f;
        float f5 = 1.0f - scaleX;
        textureView.setTranslationX(((textureView.getPivotX() - width) * f5) + textureView.getTranslationX());
        textureView.setTranslationY(((textureView.getPivotY() - f4) * f5) + textureView.getTranslationY());
        textureView.setPivotX(width);
        textureView.setPivotY(f4);
        ValueAnimator valueAnimator = nw9Var.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            nw9Var.Y = null;
        }
        nw9Var.W = z;
        textureView.animate().scaleX(f3).scaleY(f3).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(j63.f).withEndAction(new q88((byte) 8, (Object) this, z)).start();
        nw9Var.j();
    }

    public final float f() {
        return Math.max(1, this.P.e0);
    }

    public final int g() {
        return Math.max(0, Math.round(Math.min(0.0f, this.P.i0) + r2.e0));
    }

    public final boolean h(float f) {
        return !this.P.T && f < ((float) g());
    }

    public final void i() {
        this.F = 0;
        nw9 nw9Var = this.P;
        nw9Var.j0 = 0.0f;
        nw9Var.F.setTranslationY(0.0f);
        FrameLayout frameLayout = nw9Var.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = nw9Var.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.L = false;
        if (nw9Var.Y == null) {
            float f = nw9Var.X;
            boolean z = nw9Var.W;
            if (f != (z ? 1.0f : 0.0f)) {
                nw9Var.X = z ? 1.0f : 0.0f;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        nw9 nw9Var = this.P;
        float f2 = nw9Var.i0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            nw9Var.i0 = max;
            setTranslationY(Math.max(0.0f, max));
            nw9Var.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-nw9Var.i0) / f()))) {
                requestLayout();
                invalidate();
                nw9Var.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        nw9 nw9Var = this.P;
        if (nw9Var.j0 != min) {
            nw9Var.j0 = min;
            if (nw9Var.T) {
                return;
            }
            float f3 = min * 0.5f;
            nw9Var.F.setTranslationY(f3);
            nw9Var.h.setTranslationY(f3);
            invalidate();
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        nw9 nw9Var = this.P;
        mva mvaVar = new mva(new on4(nw9Var.i0 + nw9Var.j0));
        mvaVar.m = cq1.j(f, f3, 1.0f);
        mvaVar.a = f2;
        mvaVar.f(1.0f);
        mvaVar.b(new f20(this, (byte) 14));
        mvaVar.a(new n32(this, f, (byte) 1));
        nw9Var.l0 = mvaVar;
        mvaVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        nw9 nw9Var = this.P;
        FrameLayout frameLayout = nw9Var.h;
        TextureView textureView = nw9Var.n;
        this.F = i;
        if (i == 1) {
            b();
            this.E = motionEvent.getRawY() - (nw9Var.i0 + nw9Var.j0);
            VelocityTracker velocityTracker = this.n;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.n = velocityTracker;
            }
            velocityTracker.clear();
            return;
        }
        if (i == 2) {
            this.E = motionEvent.getRawY();
            return;
        }
        if (i == 3) {
            this.J = Math.max(1.0f, (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0)));
            this.M = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.N = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
            textureView.animate().cancel();
            textureView.setPivotX((this.M - frameLayout.getLeft()) - textureView.getLeft());
            textureView.setPivotY((this.N - frameLayout.getTop()) - textureView.getTop());
            frameLayout.setTranslationY(0.0f);
            ol.r(nw9Var.q0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        kw9 kw9Var;
        super.onDescendantInvalidated(view, view2);
        nw9 nw9Var = this.P;
        if (view2 == nw9Var.n) {
            if (nw9Var.F0 >= 0) {
                float min = Math.min(1.0f, (SystemClock.uptimeMillis() - nw9Var.F0) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                nw9Var.z0 = lo2.f(cos, nw9Var.B0, nw9Var.D0);
                nw9Var.A0 = lo2.f(cos, nw9Var.C0, nw9Var.E0);
                if (min >= 1.0f) {
                    nw9Var.F0 = -1L;
                }
                invalidate();
            }
            mw9 mw9Var = nw9Var.f;
            if (Build.VERSION.SDK_INT < 31 || (kw9Var = nw9Var.s) == null || mw9Var == null) {
                return;
            }
            kw9Var.a(mw9Var.getWidth(), mw9Var.getHeight());
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int c;
        nw9 nw9Var = this.P;
        if (!nw9Var.J0 && !nw9Var.K.I && nw9Var.V == null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.y = motionEvent.getX();
                this.E = motionEvent.getRawY();
                this.F = 0;
                this.G = h(motionEvent.getY());
                if (!this.r.isFinished()) {
                    b();
                    m(1, motionEvent);
                    return true;
                }
                if (this.G) {
                    return true;
                }
            } else if ((actionMasked == 2 || actionMasked == 5) && this.F == 0 && (c = c(motionEvent)) != 0) {
                m(c, motionEvent);
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        nw9 nw9Var = this.P;
        LinearLayout linearLayout = nw9Var.G;
        ara araVar = nw9Var.F;
        TextureView textureView = nw9Var.n;
        UndoView undoView = nw9Var.J;
        eu5 eu5Var = nw9Var.R;
        FrameLayout frameLayout = nw9Var.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.L) {
            this.L = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = nw9Var.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = nw9Var.E;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = eu5Var.a;
        araVar.layout(i7, this.I, araVar.getMeasuredWidth() + i7, araVar.getMeasuredHeight() + this.I);
        int M = (i6 - eu5Var.d) - ol.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - ol.M(8.0f);
        undoView.layout(ol.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + ol.M(8.0f) + i7, M2);
        nw9Var.K.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.O) {
            this.O = false;
            if (nw9Var.T) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new uv9(nw9Var, (byte) 8)).start();
            } else {
                j(getHeight() - nw9Var.e0);
                a(0.0f, 350L, null);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        nw9 nw9Var = this.P;
        FrameLayout frameLayout = nw9Var.h;
        jra jraVar = nw9Var.K;
        ara araVar = nw9Var.F;
        Display defaultDisplay = nw9Var.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        boolean z = point.x > point.y;
        if (nw9Var.S != z || !this.H) {
            boolean z2 = this.H;
            nw9Var.S = z;
            this.H = true;
            b();
            i();
            nw9Var.i0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            jraVar.a(false);
            if (z2 && !ol.P1() && nw9Var.S == nw9Var.h() && !nw9Var.T) {
                nw9Var.m(true, false);
            }
            if (!nw9Var.g()) {
                nw9Var.a0 = false;
                ol.r(nw9Var.Z);
                nw9Var.l(false, false);
            }
            nw9Var.k(true, false);
            nw9Var.r();
            nw9Var.t();
            invalidate();
        }
        eu5 eu5Var = nw9Var.R;
        int i3 = eu5Var.a;
        int i4 = eu5Var.d;
        int i5 = eu5Var.b;
        int i6 = (size - i3) - eu5Var.c;
        float f = nw9Var.U;
        araVar.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), 0);
        nw9Var.G.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(92.0f), TLObject.FLAG_30));
        nw9Var.J.measure(np8.f(16.0f, i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        jraVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        nw9Var.y.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(64.0f) + araVar.getMeasuredHeight() + i5, TLObject.FLAG_30));
        nw9Var.E.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(164.0f) + i4, TLObject.FLAG_30));
        View backButton = araVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            nw9Var.h0 = araVar.getMeasuredHeight() - backButton.getBottom();
            if (nw9Var.f0 != top || nw9Var.g0 != height + left) {
                nw9Var.f0 = top;
                nw9Var.g0 = height + left;
                invalidate();
            }
        } else if (nw9Var.g0 == 0) {
            nw9Var.g0 = ol.M(29.0f);
            post(new lw9(this, (byte) 0));
        }
        float M = i6 - (ol.M(7.0f) << 1);
        float f2 = nw9Var.t0;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        nw9Var.e0 = Math.max(i5, size2 - ((ol.M(8.0f) + (ol.M(92.0f) + (ol.M(16.0f) + (((ol.M(7.0f) + (araVar.getMeasuredHeight() + nw9Var.f0)) - nw9Var.h0) + Math.min(Math.round(M / f2), (int) (size2 * 0.45f)))))) + i4));
        nw9Var.d0 = Math.max(g() + nw9Var.f0, i5);
        this.I = Math.round(ol.V1(f, r10, i5));
        int M2 = ol.M(7.0f) + eu5Var.a;
        int M3 = (ol.M(7.0f) + (araVar.getMeasuredHeight() + nw9Var.d0)) - nw9Var.h0;
        int round = Math.round(ol.V1(f, M2, 0));
        int round2 = Math.round(ol.V1(f, M3, 0));
        int round3 = Math.round(ol.V1(f, M2 + r8, size));
        int round4 = Math.round(ol.V1(f, M3 + r9, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f3 = nw9Var.t0;
        float f4 = f3 > 0.0f ? f3 : 1.7777778f;
        float min = Math.min(rect.width() / f4, rect.height());
        float max = Math.max(rect.width() / f4, rect.height());
        nw9Var.b0 = min;
        nw9Var.c0 = max;
        float S1 = ol.S1(min, max, nw9Var.X);
        int round5 = Math.round(S1);
        int round6 = Math.round(S1 * f4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nw9Var.n.getLayoutParams();
        if (layoutParams.width != round6 || layoutParams.height != round5) {
            layoutParams.width = round6;
            layoutParams.height = round5;
            frameLayout.forceLayout();
        }
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(rect.height(), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        int c;
        nw9 nw9Var = this.P;
        FrameLayout frameLayout = nw9Var.h;
        TextureView textureView = nw9Var.n;
        if (!nw9Var.J0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.y = motionEvent.getX();
                this.E = motionEvent.getRawY();
                this.F = 0;
                this.G = h(motionEvent.getY());
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6 && this.F == 3) {
                                e();
                                return true;
                            }
                        }
                    }
                }
                if (this.F == 0 && !this.G && (c = c(motionEvent)) != 0) {
                    m(c, motionEvent);
                }
                int i = this.F;
                if (i == 1) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                    this.n.addMovement(obtain);
                    obtain.recycle();
                    k(motionEvent.getRawY() - this.E);
                    return true;
                }
                if (i == 2) {
                    frameLayout.setTranslationY(motionEvent.getRawY() - this.E);
                    return true;
                }
                if (i == 3 && motionEvent.getPointerCount() >= 2) {
                    float height = (!nw9Var.g() || textureView.getHeight() <= 0) ? 1.0f : nw9Var.b0 / textureView.getHeight();
                    float max = Math.max(0.5f * height, Math.min(height * 4.0f, ((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / this.J));
                    textureView.setScaleX(max);
                    textureView.setScaleY(max);
                    textureView.setTranslationX(((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f) - this.M);
                    textureView.setTranslationY(((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f) - this.N);
                }
            }
            boolean z = motionEvent.getActionMasked() == 1;
            int i2 = this.F;
            if (i2 == 1) {
                this.n.computeCurrentVelocity(1000);
                float yVelocity = this.n.getYVelocity();
                int height2 = getHeight() - nw9Var.e0;
                if (nw9Var.i0 < 0.0f) {
                    float f2 = f();
                    if (!z || Math.abs(yVelocity) < this.w) {
                        f = 0.0f;
                    } else {
                        f = Math.max(-r4, Math.min(this.x, yVelocity));
                    }
                    if (nw9Var.j0 < 0.0f) {
                        l(-f2, 0.0f, 380.0f);
                    } else {
                        b();
                        int round = Math.round(nw9Var.i0);
                        int round2 = Math.round(f);
                        float f3 = -f2;
                        int round3 = Math.round(f3);
                        OverScroller overScroller = this.r;
                        overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                        if (overScroller.getFinalY() > f3) {
                            if (nw9Var.e0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + nw9Var.R.b) {
                                overScroller.abortAnimation();
                                l(f3, f, 180.0f);
                            }
                        }
                        postOnAnimation(this.s);
                    }
                } else if (!z || (yVelocity <= ol.M(700.0f) && (nw9Var.i0 <= height2 / 3.0f || yVelocity <= (-ol.M(300.0f))))) {
                    a(0.0f, 250L, null);
                } else {
                    nw9Var.dismiss();
                }
            } else if (i2 == 2) {
                if (!z || Math.abs(frameLayout.getTranslationY()) <= ol.M(120.0f)) {
                    frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(j63.f).start();
                } else {
                    nw9Var.m(false, true);
                    nw9Var.a.setRequestedOrientation(-1);
                }
            } else if (i2 == 3) {
                e();
            } else if (z && this.G && h(motionEvent.getY())) {
                nw9Var.dismiss();
            } else if (z && nw9Var.T) {
                nw9Var.k(!nw9Var.n0, true);
            }
            this.F = 0;
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        nw9 nw9Var = this.P;
        if (nw9Var.n != null) {
            nw9Var.v();
        }
    }
}
