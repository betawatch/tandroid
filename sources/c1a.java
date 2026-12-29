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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class c1a extends FrameLayout {
    public float H;
    public int I;
    public boolean J;
    public boolean K;
    public int L;
    public float M;
    public final Paint N;
    public boolean O;
    public float P;
    public float Q;
    public boolean R;
    public final /* synthetic */ d1a S;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final b1a s;
    public final int w;
    public final int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1a(d1a d1aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.S = d1aVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new b1a(this, (byte) 1);
        this.N = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, n0a n0aVar) {
        float max = Math.max(-f(), f);
        b();
        d1a d1aVar = this.S;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(d1aVar.l0 + d1aVar.m0, max);
        d1aVar.n0 = ofFloat;
        ofFloat.setDuration(j);
        d1aVar.n0.setInterpolator(i63.h);
        d1aVar.n0.addUpdateListener(new h09(this, (byte) 21));
        d1aVar.n0.addListener(new yx(this, n0aVar, (byte) 10));
        d1aVar.n0.start();
    }

    public final void b() {
        d1a d1aVar = this.S;
        sza szaVar = d1aVar.o0;
        if (szaVar != null) {
            d1aVar.o0 = null;
            szaVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = d1aVar.n0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            d1aVar.n0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        d1a d1aVar = this.S;
        if (d1aVar.W && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.H;
        if (Math.abs(rawY) <= this.h || Math.abs(rawY) <= Math.abs(motionEvent.getX() - this.y)) {
            return 0;
        }
        return d1aVar.W ? 2 : 1;
    }

    public final void d(Canvas canvas) {
        d1a d1aVar = this.S;
        float f = d1aVar.X;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, d1aVar.U.b)) * d1aVar.j0;
            float width = getWidth();
            float height = getHeight() + d1aVar.j0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, width, height);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((d1aVar.C0 != 0 || d1aVar.D0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = d1aVar.m0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(nm.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, d1aVar.C0 | (-16777216), d1aVar.D0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(d1aVar.C0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(so2.p(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a1a a1aVar;
        d1a d1aVar = this.S;
        c1a c1aVar = d1aVar.f;
        if (Build.VERSION.SDK_INT >= 31 && (a1aVar = d1aVar.s) != null && c1aVar != null) {
            a1aVar.a(c1aVar.getWidth(), c1aVar.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        this.I = 0;
        d1a d1aVar = this.S;
        TextureView textureView = d1aVar.n;
        int height = textureView.getHeight();
        if (!d1aVar.g() || height <= 0 || d1aVar.f0 <= d1aVar.e0) {
            textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(i63.f).start();
            d1aVar.j();
            return;
        }
        float scaleX = textureView.getScaleX();
        float f = height;
        float f2 = f * scaleX;
        boolean z = Math.abs(f2 - d1aVar.f0) < Math.abs(f2 - d1aVar.e0);
        float f3 = (z ? d1aVar.f0 : d1aVar.e0) / f;
        float width = textureView.getWidth() / 2.0f;
        float f4 = f / 2.0f;
        float f5 = 1.0f - scaleX;
        textureView.setTranslationX(((textureView.getPivotX() - width) * f5) + textureView.getTranslationX());
        textureView.setTranslationY(((textureView.getPivotY() - f4) * f5) + textureView.getTranslationY());
        textureView.setPivotX(width);
        textureView.setPivotY(f4);
        ValueAnimator valueAnimator = d1aVar.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            d1aVar.b0 = null;
        }
        d1aVar.Z = z;
        textureView.animate().scaleX(f3).scaleY(f3).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(i63.f).withEndAction(new f18((Object) this, z, (byte) 9)).start();
        d1aVar.j();
    }

    public final float f() {
        return Math.max(1, this.S.h0);
    }

    public final int g() {
        return Math.max(0, Math.round(Math.min(0.0f, this.S.l0) + r2.h0));
    }

    public final boolean h(float f) {
        return !this.S.W && f < ((float) g());
    }

    public final void i() {
        this.I = 0;
        d1a d1aVar = this.S;
        d1aVar.m0 = 0.0f;
        d1aVar.I.setTranslationY(0.0f);
        FrameLayout frameLayout = d1aVar.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = d1aVar.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.O = false;
        if (d1aVar.b0 == null) {
            float f = d1aVar.a0;
            boolean z = d1aVar.Z;
            if (f != (z ? 1.0f : 0.0f)) {
                d1aVar.a0 = z ? 1.0f : 0.0f;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        d1a d1aVar = this.S;
        float f2 = d1aVar.l0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            d1aVar.l0 = max;
            setTranslationY(Math.max(0.0f, max));
            d1aVar.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-d1aVar.l0) / f()))) {
                requestLayout();
                invalidate();
                d1aVar.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        d1a d1aVar = this.S;
        if (d1aVar.m0 != min) {
            d1aVar.m0 = min;
            if (d1aVar.W) {
                return;
            }
            float f3 = min * 0.5f;
            d1aVar.I.setTranslationY(f3);
            d1aVar.h.setTranslationY(f3);
            invalidate();
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        d1a d1aVar = this.S;
        sza szaVar = new sza(new pp4(d1aVar.l0 + d1aVar.m0));
        szaVar.m = oq1.k(f, f3, 1.0f);
        szaVar.a = f2;
        szaVar.f(1.0f);
        szaVar.b(new j30(this, (byte) 14));
        szaVar.a(new m32(this, f, (byte) 1));
        d1aVar.o0 = szaVar;
        szaVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        d1a d1aVar = this.S;
        FrameLayout frameLayout = d1aVar.h;
        TextureView textureView = d1aVar.n;
        this.I = i;
        if (i == 1) {
            b();
            this.H = motionEvent.getRawY() - (d1aVar.l0 + d1aVar.m0);
            VelocityTracker velocityTracker = this.n;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.n = velocityTracker;
            }
            velocityTracker.clear();
            return;
        }
        if (i == 2) {
            this.H = motionEvent.getRawY();
            return;
        }
        if (i == 3) {
            this.M = Math.max(1.0f, (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0)));
            this.P = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.Q = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
            textureView.animate().cancel();
            textureView.setPivotX((this.P - frameLayout.getLeft()) - textureView.getLeft());
            textureView.setPivotY((this.Q - frameLayout.getTop()) - textureView.getTop());
            frameLayout.setTranslationY(0.0f);
            nm.r(d1aVar.t0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        a1a a1aVar;
        super.onDescendantInvalidated(view, view2);
        d1a d1aVar = this.S;
        if (view2 == d1aVar.n) {
            if (d1aVar.I0 >= 0) {
                float min = Math.min(1.0f, (SystemClock.uptimeMillis() - d1aVar.I0) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                d1aVar.C0 = so2.f(cos, d1aVar.E0, d1aVar.G0);
                d1aVar.D0 = so2.f(cos, d1aVar.F0, d1aVar.H0);
                if (min >= 1.0f) {
                    d1aVar.I0 = -1L;
                }
                invalidate();
            }
            c1a c1aVar = d1aVar.f;
            if (Build.VERSION.SDK_INT < 31 || (a1aVar = d1aVar.s) == null || c1aVar == null) {
                return;
            }
            a1aVar.a(c1aVar.getWidth(), c1aVar.getHeight());
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int c;
        d1a d1aVar = this.S;
        if (!d1aVar.M0 && !d1aVar.N.L && d1aVar.Y == null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.y = motionEvent.getX();
                this.H = motionEvent.getRawY();
                this.I = 0;
                this.J = h(motionEvent.getY());
                if (!this.r.isFinished()) {
                    b();
                    m(1, motionEvent);
                    return true;
                }
                if (this.J) {
                    return true;
                }
            } else if ((actionMasked == 2 || actionMasked == 5) && this.I == 0 && (c = c(motionEvent)) != 0) {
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
        d1a d1aVar = this.S;
        LinearLayout linearLayout = d1aVar.J;
        gva gvaVar = d1aVar.I;
        TextureView textureView = d1aVar.n;
        UndoView undoView = d1aVar.M;
        ex5 ex5Var = d1aVar.U;
        FrameLayout frameLayout = d1aVar.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.O) {
            this.O = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = d1aVar.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = d1aVar.H;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = ex5Var.a;
        gvaVar.layout(i7, this.L, gvaVar.getMeasuredWidth() + i7, gvaVar.getMeasuredHeight() + this.L);
        int M = (i6 - ex5Var.d) - nm.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - nm.M(8.0f);
        undoView.layout(nm.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + nm.M(8.0f) + i7, M2);
        d1aVar.N.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.R) {
            this.R = false;
            if (d1aVar.W) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new n0a(d1aVar, (byte) 8)).start();
            } else {
                j(getHeight() - d1aVar.h0);
                a(0.0f, 350L, null);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        d1a d1aVar = this.S;
        FrameLayout frameLayout = d1aVar.h;
        pva pvaVar = d1aVar.N;
        gva gvaVar = d1aVar.I;
        Display defaultDisplay = d1aVar.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        boolean z = point.x > point.y;
        if (d1aVar.V != z || !this.K) {
            boolean z2 = this.K;
            d1aVar.V = z;
            this.K = true;
            b();
            i();
            d1aVar.l0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            pvaVar.a(false);
            if (z2 && !nm.S1() && d1aVar.V == d1aVar.h() && !d1aVar.W) {
                d1aVar.m(true, false);
            }
            if (!d1aVar.g()) {
                d1aVar.d0 = false;
                nm.r(d1aVar.c0);
                d1aVar.l(false, false);
            }
            d1aVar.k(true, false);
            d1aVar.r();
            d1aVar.t();
            invalidate();
        }
        ex5 ex5Var = d1aVar.U;
        int i3 = ex5Var.a;
        int i4 = ex5Var.d;
        int i5 = ex5Var.b;
        int i6 = (size - i3) - ex5Var.c;
        float f = d1aVar.X;
        gvaVar.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), 0);
        d1aVar.J.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(92.0f), TLObject.FLAG_30));
        d1aVar.M.measure(nu8.g(16.0f, i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        pvaVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        d1aVar.y.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + gvaVar.getMeasuredHeight() + i5, TLObject.FLAG_30));
        d1aVar.H.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(164.0f) + i4, TLObject.FLAG_30));
        View backButton = gvaVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            d1aVar.k0 = gvaVar.getMeasuredHeight() - backButton.getBottom();
            if (d1aVar.i0 != top || d1aVar.j0 != height + left) {
                d1aVar.i0 = top;
                d1aVar.j0 = height + left;
                invalidate();
            }
        } else if (d1aVar.j0 == 0) {
            d1aVar.j0 = nm.M(29.0f);
            post(new b1a(this, (byte) 0));
        }
        float M = i6 - (nm.M(7.0f) << 1);
        float f2 = d1aVar.w0;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        d1aVar.h0 = Math.max(i5, size2 - ((nm.M(8.0f) + (nm.M(92.0f) + (nm.M(16.0f) + (((nm.M(7.0f) + (gvaVar.getMeasuredHeight() + d1aVar.i0)) - d1aVar.k0) + Math.min(Math.round(M / f2), (int) (size2 * 0.45f)))))) + i4));
        d1aVar.g0 = Math.max(g() + d1aVar.i0, i5);
        this.L = Math.round(nm.Y1(f, r10, i5));
        int M2 = nm.M(7.0f) + ex5Var.a;
        int M3 = (nm.M(7.0f) + (gvaVar.getMeasuredHeight() + d1aVar.g0)) - d1aVar.k0;
        int round = Math.round(nm.Y1(f, M2, 0));
        int round2 = Math.round(nm.Y1(f, M3, 0));
        int round3 = Math.round(nm.Y1(f, M2 + r8, size));
        int round4 = Math.round(nm.Y1(f, M3 + r9, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f3 = d1aVar.w0;
        float f4 = f3 > 0.0f ? f3 : 1.7777778f;
        float min = Math.min(rect.width() / f4, rect.height());
        float max = Math.max(rect.width() / f4, rect.height());
        d1aVar.e0 = min;
        d1aVar.f0 = max;
        float V1 = nm.V1(min, max, d1aVar.a0);
        int round5 = Math.round(V1);
        int round6 = Math.round(V1 * f4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d1aVar.n.getLayoutParams();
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
        d1a d1aVar = this.S;
        FrameLayout frameLayout = d1aVar.h;
        TextureView textureView = d1aVar.n;
        if (!d1aVar.M0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.y = motionEvent.getX();
                this.H = motionEvent.getRawY();
                this.I = 0;
                this.J = h(motionEvent.getY());
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6 && this.I == 3) {
                                e();
                                return true;
                            }
                        }
                    }
                }
                if (this.I == 0 && !this.J && (c = c(motionEvent)) != 0) {
                    m(c, motionEvent);
                }
                int i = this.I;
                if (i == 1) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                    this.n.addMovement(obtain);
                    obtain.recycle();
                    k(motionEvent.getRawY() - this.H);
                    return true;
                }
                if (i == 2) {
                    frameLayout.setTranslationY(motionEvent.getRawY() - this.H);
                    return true;
                }
                if (i == 3 && motionEvent.getPointerCount() >= 2) {
                    float height = (!d1aVar.g() || textureView.getHeight() <= 0) ? 1.0f : d1aVar.e0 / textureView.getHeight();
                    float max = Math.max(0.5f * height, Math.min(height * 4.0f, ((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / this.M));
                    textureView.setScaleX(max);
                    textureView.setScaleY(max);
                    textureView.setTranslationX(((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f) - this.P);
                    textureView.setTranslationY(((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f) - this.Q);
                }
            }
            boolean z = motionEvent.getActionMasked() == 1;
            int i2 = this.I;
            if (i2 == 1) {
                this.n.computeCurrentVelocity(1000);
                float yVelocity = this.n.getYVelocity();
                int height2 = getHeight() - d1aVar.h0;
                if (d1aVar.l0 < 0.0f) {
                    float f2 = f();
                    if (!z || Math.abs(yVelocity) < this.w) {
                        f = 0.0f;
                    } else {
                        f = Math.max(-r4, Math.min(this.x, yVelocity));
                    }
                    if (d1aVar.m0 < 0.0f) {
                        l(-f2, 0.0f, 380.0f);
                    } else {
                        b();
                        int round = Math.round(d1aVar.l0);
                        int round2 = Math.round(f);
                        float f3 = -f2;
                        int round3 = Math.round(f3);
                        OverScroller overScroller = this.r;
                        overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                        if (overScroller.getFinalY() > f3) {
                            if (d1aVar.h0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + d1aVar.U.b) {
                                overScroller.abortAnimation();
                                l(f3, f, 180.0f);
                            }
                        }
                        postOnAnimation(this.s);
                    }
                } else if (!z || (yVelocity <= nm.M(700.0f) && (d1aVar.l0 <= height2 / 3.0f || yVelocity <= (-nm.M(300.0f))))) {
                    a(0.0f, 250L, null);
                } else {
                    d1aVar.dismiss();
                }
            } else if (i2 == 2) {
                if (!z || Math.abs(frameLayout.getTranslationY()) <= nm.M(120.0f)) {
                    frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(i63.f).start();
                } else {
                    d1aVar.m(false, true);
                    d1aVar.a.setRequestedOrientation(-1);
                }
            } else if (i2 == 3) {
                e();
            } else if (z && this.J && h(motionEvent.getY())) {
                d1aVar.dismiss();
            } else if (z && d1aVar.W) {
                d1aVar.k(!d1aVar.q0, true);
            }
            this.I = 0;
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        d1a d1aVar = this.S;
        if (d1aVar.n != null) {
            d1aVar.v();
        }
    }
}
