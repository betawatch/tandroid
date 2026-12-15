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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c0a extends FrameLayout {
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
    public final /* synthetic */ d0a P;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final b0a s;
    public final int w;
    public final int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0a(d0a d0aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.P = d0aVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new b0a(this, (byte) 1);
        this.K = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, kz9 kz9Var) {
        float max = Math.max(-f(), f);
        b();
        d0a d0aVar = this.P;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(d0aVar.i0 + d0aVar.j0, max);
        d0aVar.k0 = ofFloat;
        ofFloat.setDuration(j);
        d0aVar.k0.setInterpolator(f73.h);
        d0aVar.k0.addUpdateListener(new f29(this, (byte) 18));
        d0aVar.k0.addListener(new nx(this, kz9Var, (byte) 10));
        d0aVar.k0.start();
    }

    public final void b() {
        d0a d0aVar = this.P;
        nza nzaVar = d0aVar.l0;
        if (nzaVar != null) {
            d0aVar.l0 = null;
            nzaVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = d0aVar.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            d0aVar.k0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        d0a d0aVar = this.P;
        if (d0aVar.T && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.E;
        if (Math.abs(rawY) <= this.h || Math.abs(rawY) <= Math.abs(motionEvent.getX() - this.y)) {
            return 0;
        }
        return d0aVar.T ? 2 : 1;
    }

    public final void d(Canvas canvas) {
        d0a d0aVar = this.P;
        float f = d0aVar.U;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, d0aVar.R.b)) * d0aVar.g0;
            float width = getWidth();
            float height = getHeight() + d0aVar.g0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, width, height);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((d0aVar.z0 != 0 || d0aVar.A0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = d0aVar.j0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(bm.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, d0aVar.z0 | (-16777216), d0aVar.A0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(d0aVar.z0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(hp2.o(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a0a a0aVar;
        d0a d0aVar = this.P;
        c0a c0aVar = d0aVar.f;
        if (Build.VERSION.SDK_INT >= 31 && (a0aVar = d0aVar.s) != null && c0aVar != null) {
            a0aVar.a(c0aVar.getWidth(), c0aVar.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        this.F = 0;
        d0a d0aVar = this.P;
        TextureView textureView = d0aVar.n;
        int height = textureView.getHeight();
        if (!d0aVar.g() || height <= 0 || d0aVar.c0 <= d0aVar.b0) {
            textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(f73.f).start();
            d0aVar.j();
            return;
        }
        float scaleX = textureView.getScaleX();
        float f = height;
        float f2 = f * scaleX;
        boolean z = Math.abs(f2 - d0aVar.c0) < Math.abs(f2 - d0aVar.b0);
        float f3 = (z ? d0aVar.c0 : d0aVar.b0) / f;
        float width = textureView.getWidth() / 2.0f;
        float f4 = f / 2.0f;
        float f5 = 1.0f - scaleX;
        textureView.setTranslationX(((textureView.getPivotX() - width) * f5) + textureView.getTranslationX());
        textureView.setTranslationY(((textureView.getPivotY() - f4) * f5) + textureView.getTranslationY());
        textureView.setPivotX(width);
        textureView.setPivotY(f4);
        ValueAnimator valueAnimator = d0aVar.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            d0aVar.Y = null;
        }
        d0aVar.W = z;
        textureView.animate().scaleX(f3).scaleY(f3).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(f73.f).withEndAction(new ic8((byte) 8, (Object) this, z)).start();
        d0aVar.j();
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
        d0a d0aVar = this.P;
        d0aVar.j0 = 0.0f;
        d0aVar.F.setTranslationY(0.0f);
        FrameLayout frameLayout = d0aVar.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = d0aVar.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.L = false;
        if (d0aVar.Y == null) {
            float f = d0aVar.X;
            boolean z = d0aVar.W;
            if (f != (z ? 1.0f : 0.0f)) {
                d0aVar.X = z ? 1.0f : 0.0f;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        d0a d0aVar = this.P;
        float f2 = d0aVar.i0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            d0aVar.i0 = max;
            setTranslationY(Math.max(0.0f, max));
            d0aVar.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-d0aVar.i0) / f()))) {
                requestLayout();
                invalidate();
                d0aVar.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        d0a d0aVar = this.P;
        if (d0aVar.j0 != min) {
            d0aVar.j0 = min;
            if (d0aVar.T) {
                return;
            }
            float f3 = min * 0.5f;
            d0aVar.F.setTranslationY(f3);
            d0aVar.h.setTranslationY(f3);
            invalidate();
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        d0a d0aVar = this.P;
        nza nzaVar = new nza(new vo4(d0aVar.i0 + d0aVar.j0));
        nzaVar.m = ds1.n(f, f3, 1.0f);
        nzaVar.a = f2;
        nzaVar.f(1.0f);
        nzaVar.b(new p20(this, (byte) 14));
        nzaVar.a(new s32(this, f, (byte) 1));
        d0aVar.l0 = nzaVar;
        nzaVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        d0a d0aVar = this.P;
        FrameLayout frameLayout = d0aVar.h;
        TextureView textureView = d0aVar.n;
        this.F = i;
        if (i == 1) {
            b();
            this.E = motionEvent.getRawY() - (d0aVar.i0 + d0aVar.j0);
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
            bm.r(d0aVar.q0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        a0a a0aVar;
        super.onDescendantInvalidated(view, view2);
        d0a d0aVar = this.P;
        if (view2 == d0aVar.n) {
            if (d0aVar.F0 >= 0) {
                float min = Math.min(1.0f, (SystemClock.uptimeMillis() - d0aVar.F0) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                d0aVar.z0 = hp2.f(cos, d0aVar.B0, d0aVar.D0);
                d0aVar.A0 = hp2.f(cos, d0aVar.C0, d0aVar.E0);
                if (min >= 1.0f) {
                    d0aVar.F0 = -1L;
                }
                invalidate();
            }
            c0a c0aVar = d0aVar.f;
            if (Build.VERSION.SDK_INT < 31 || (a0aVar = d0aVar.s) == null || c0aVar == null) {
                return;
            }
            a0aVar.a(c0aVar.getWidth(), c0aVar.getHeight());
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int c;
        d0a d0aVar = this.P;
        if (!d0aVar.J0 && !d0aVar.K.I && d0aVar.V == null) {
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
        d0a d0aVar = this.P;
        LinearLayout linearLayout = d0aVar.G;
        cva cvaVar = d0aVar.F;
        TextureView textureView = d0aVar.n;
        UndoView undoView = d0aVar.J;
        vw5 vw5Var = d0aVar.R;
        FrameLayout frameLayout = d0aVar.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.L) {
            this.L = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = d0aVar.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = d0aVar.E;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = vw5Var.a;
        cvaVar.layout(i7, this.I, cvaVar.getMeasuredWidth() + i7, cvaVar.getMeasuredHeight() + this.I);
        int M = (i6 - vw5Var.d) - bm.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - bm.M(8.0f);
        undoView.layout(bm.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + bm.M(8.0f) + i7, M2);
        d0aVar.K.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.O) {
            this.O = false;
            if (d0aVar.T) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new kz9(d0aVar, (byte) 8)).start();
            } else {
                j(getHeight() - d0aVar.e0);
                a(0.0f, 350L, null);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        d0a d0aVar = this.P;
        FrameLayout frameLayout = d0aVar.h;
        lva lvaVar = d0aVar.K;
        cva cvaVar = d0aVar.F;
        Display defaultDisplay = d0aVar.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        boolean z = point.x > point.y;
        if (d0aVar.S != z || !this.H) {
            boolean z2 = this.H;
            d0aVar.S = z;
            this.H = true;
            b();
            i();
            d0aVar.i0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            lvaVar.a(false);
            if (z2 && !bm.R1() && d0aVar.S == d0aVar.h() && !d0aVar.T) {
                d0aVar.m(true, false);
            }
            if (!d0aVar.g()) {
                d0aVar.a0 = false;
                bm.r(d0aVar.Z);
                d0aVar.l(false, false);
            }
            d0aVar.k(true, false);
            d0aVar.r();
            d0aVar.t();
            invalidate();
        }
        vw5 vw5Var = d0aVar.R;
        int i3 = vw5Var.a;
        int i4 = vw5Var.d;
        int i5 = vw5Var.b;
        int i6 = (size - i3) - vw5Var.c;
        float f = d0aVar.U;
        cvaVar.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), 0);
        d0aVar.G.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(92.0f), TLObject.FLAG_30));
        d0aVar.J.measure(dt8.f(16.0f, i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        lvaVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        d0aVar.y.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + cvaVar.getMeasuredHeight() + i5, TLObject.FLAG_30));
        d0aVar.E.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(164.0f) + i4, TLObject.FLAG_30));
        View backButton = cvaVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            d0aVar.h0 = cvaVar.getMeasuredHeight() - backButton.getBottom();
            if (d0aVar.f0 != top || d0aVar.g0 != height + left) {
                d0aVar.f0 = top;
                d0aVar.g0 = height + left;
                invalidate();
            }
        } else if (d0aVar.g0 == 0) {
            d0aVar.g0 = bm.M(29.0f);
            post(new b0a(this, (byte) 0));
        }
        float M = i6 - (bm.M(7.0f) << 1);
        float f2 = d0aVar.t0;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        d0aVar.e0 = Math.max(i5, size2 - ((bm.M(8.0f) + (bm.M(92.0f) + (bm.M(16.0f) + (((bm.M(7.0f) + (cvaVar.getMeasuredHeight() + d0aVar.f0)) - d0aVar.h0) + Math.min(Math.round(M / f2), (int) (size2 * 0.45f)))))) + i4));
        d0aVar.d0 = Math.max(g() + d0aVar.f0, i5);
        this.I = Math.round(bm.X1(f, r10, i5));
        int M2 = bm.M(7.0f) + vw5Var.a;
        int M3 = (bm.M(7.0f) + (cvaVar.getMeasuredHeight() + d0aVar.d0)) - d0aVar.h0;
        int round = Math.round(bm.X1(f, M2, 0));
        int round2 = Math.round(bm.X1(f, M3, 0));
        int round3 = Math.round(bm.X1(f, M2 + r8, size));
        int round4 = Math.round(bm.X1(f, M3 + r9, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f3 = d0aVar.t0;
        float f4 = f3 > 0.0f ? f3 : 1.7777778f;
        float min = Math.min(rect.width() / f4, rect.height());
        float max = Math.max(rect.width() / f4, rect.height());
        d0aVar.b0 = min;
        d0aVar.c0 = max;
        float U1 = bm.U1(min, max, d0aVar.X);
        int round5 = Math.round(U1);
        int round6 = Math.round(U1 * f4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d0aVar.n.getLayoutParams();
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
        d0a d0aVar = this.P;
        FrameLayout frameLayout = d0aVar.h;
        TextureView textureView = d0aVar.n;
        if (!d0aVar.J0) {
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
                    float height = (!d0aVar.g() || textureView.getHeight() <= 0) ? 1.0f : d0aVar.b0 / textureView.getHeight();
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
                int height2 = getHeight() - d0aVar.e0;
                if (d0aVar.i0 < 0.0f) {
                    float f2 = f();
                    if (!z || Math.abs(yVelocity) < this.w) {
                        f = 0.0f;
                    } else {
                        f = Math.max(-r4, Math.min(this.x, yVelocity));
                    }
                    if (d0aVar.j0 < 0.0f) {
                        l(-f2, 0.0f, 380.0f);
                    } else {
                        b();
                        int round = Math.round(d0aVar.i0);
                        int round2 = Math.round(f);
                        float f3 = -f2;
                        int round3 = Math.round(f3);
                        OverScroller overScroller = this.r;
                        overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                        if (overScroller.getFinalY() > f3) {
                            if (d0aVar.e0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + d0aVar.R.b) {
                                overScroller.abortAnimation();
                                l(f3, f, 180.0f);
                            }
                        }
                        postOnAnimation(this.s);
                    }
                } else if (!z || (yVelocity <= bm.M(700.0f) && (d0aVar.i0 <= height2 / 3.0f || yVelocity <= (-bm.M(300.0f))))) {
                    a(0.0f, 250L, null);
                } else {
                    d0aVar.dismiss();
                }
            } else if (i2 == 2) {
                if (!z || Math.abs(frameLayout.getTranslationY()) <= bm.M(120.0f)) {
                    frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(f73.f).start();
                } else {
                    d0aVar.m(false, true);
                    d0aVar.a.setRequestedOrientation(-1);
                }
            } else if (i2 == 3) {
                e();
            } else if (z && this.G && h(motionEvent.getY())) {
                d0aVar.dismiss();
            } else if (z && d0aVar.T) {
                d0aVar.k(!d0aVar.n0, true);
            }
            this.F = 0;
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        d0a d0aVar = this.P;
        if (d0aVar.n != null) {
            d0aVar.v();
        }
    }
}
