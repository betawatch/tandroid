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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q7a extends FrameLayout {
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
    public final /* synthetic */ r7a S;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final p7a s;
    public final int w;
    public final int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7a(r7a r7aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.S = r7aVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new p7a(this, (byte) 1);
        this.N = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, y6a y6aVar) {
        float max = Math.max(-f(), f);
        b();
        r7a r7aVar = this.S;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(r7aVar.l0 + r7aVar.m0, max);
        r7aVar.n0 = ofFloat;
        ofFloat.setDuration(j);
        r7aVar.n0.setInterpolator(i83.h);
        r7aVar.n0.addUpdateListener(new v79(this, (byte) 19));
        r7aVar.n0.addListener(new px(this, y6aVar, (byte) 10));
        r7aVar.n0.start();
    }

    public final void b() {
        r7a r7aVar = this.S;
        j7b j7bVar = r7aVar.o0;
        if (j7bVar != null) {
            r7aVar.o0 = null;
            j7bVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = r7aVar.n0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            r7aVar.n0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        r7a r7aVar = this.S;
        if (r7aVar.W && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.H;
        if (Math.abs(rawY) <= this.h || Math.abs(rawY) <= Math.abs(motionEvent.getX() - this.y)) {
            return 0;
        }
        return r7aVar.W ? 2 : 1;
    }

    public final void d(Canvas canvas) {
        r7a r7aVar = this.S;
        float f = r7aVar.X;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, r7aVar.U.b)) * r7aVar.j0;
            float width = getWidth();
            float height = getHeight() + r7aVar.j0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, width, height);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((r7aVar.C0 != 0 || r7aVar.D0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = r7aVar.m0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(cm.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, r7aVar.C0 | (-16777216), r7aVar.D0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(r7aVar.C0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(lq2.o(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        o7a o7aVar;
        r7a r7aVar = this.S;
        q7a q7aVar = r7aVar.f;
        if (Build.VERSION.SDK_INT >= 31 && (o7aVar = r7aVar.s) != null && q7aVar != null) {
            o7aVar.a(q7aVar.getWidth(), q7aVar.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        this.I = 0;
        r7a r7aVar = this.S;
        TextureView textureView = r7aVar.n;
        int height = textureView.getHeight();
        if (!r7aVar.g() || height <= 0 || r7aVar.f0 <= r7aVar.e0) {
            textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(i83.f).start();
            r7aVar.j();
            return;
        }
        float scaleX = textureView.getScaleX();
        float f = height;
        float f2 = f * scaleX;
        boolean z = Math.abs(f2 - r7aVar.f0) < Math.abs(f2 - r7aVar.e0);
        float f3 = (z ? r7aVar.f0 : r7aVar.e0) / f;
        float width = textureView.getWidth() / 2.0f;
        float f4 = f / 2.0f;
        float f5 = 1.0f - scaleX;
        textureView.setTranslationX(((textureView.getPivotX() - width) * f5) + textureView.getTranslationX());
        textureView.setTranslationY(((textureView.getPivotY() - f4) * f5) + textureView.getTranslationY());
        textureView.setPivotX(width);
        textureView.setPivotY(f4);
        ValueAnimator valueAnimator = r7aVar.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            r7aVar.b0 = null;
        }
        r7aVar.Z = z;
        textureView.animate().scaleX(f3).scaleY(f3).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(i83.f).withEndAction(new lb8((byte) 8, (Object) this, z)).start();
        r7aVar.j();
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
        r7a r7aVar = this.S;
        r7aVar.m0 = 0.0f;
        r7aVar.I.setTranslationY(0.0f);
        FrameLayout frameLayout = r7aVar.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = r7aVar.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.O = false;
        if (r7aVar.b0 == null) {
            float f = r7aVar.a0;
            boolean z = r7aVar.Z;
            if (f != (z ? 1.0f : 0.0f)) {
                r7aVar.a0 = z ? 1.0f : 0.0f;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        r7a r7aVar = this.S;
        float f2 = r7aVar.l0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            r7aVar.l0 = max;
            setTranslationY(Math.max(0.0f, max));
            r7aVar.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-r7aVar.l0) / f()))) {
                requestLayout();
                invalidate();
                r7aVar.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        r7a r7aVar = this.S;
        if (r7aVar.m0 != min) {
            r7aVar.m0 = min;
            if (r7aVar.W) {
                return;
            }
            float f3 = min * 0.5f;
            r7aVar.I.setTranslationY(f3);
            r7aVar.h.setTranslationY(f3);
            invalidate();
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        r7a r7aVar = this.S;
        j7b j7bVar = new j7b(new ns4(r7aVar.l0 + r7aVar.m0));
        j7bVar.m = fr1.k(f, f3, 1.0f);
        j7bVar.a = f2;
        j7bVar.f(1.0f);
        j7bVar.b(new z20(this, (byte) 14));
        j7bVar.a(new t42(this, f, (byte) 1));
        r7aVar.o0 = j7bVar;
        j7bVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        r7a r7aVar = this.S;
        FrameLayout frameLayout = r7aVar.h;
        TextureView textureView = r7aVar.n;
        this.I = i;
        if (i == 1) {
            b();
            this.H = motionEvent.getRawY() - (r7aVar.l0 + r7aVar.m0);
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
            cm.r(r7aVar.t0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        o7a o7aVar;
        super.onDescendantInvalidated(view, view2);
        r7a r7aVar = this.S;
        if (view2 == r7aVar.n) {
            if (r7aVar.I0 >= 0) {
                float min = Math.min(1.0f, (SystemClock.uptimeMillis() - r7aVar.I0) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                r7aVar.C0 = lq2.f(cos, r7aVar.E0, r7aVar.G0);
                r7aVar.D0 = lq2.f(cos, r7aVar.F0, r7aVar.H0);
                if (min >= 1.0f) {
                    r7aVar.I0 = -1L;
                }
                invalidate();
            }
            q7a q7aVar = r7aVar.f;
            if (Build.VERSION.SDK_INT < 31 || (o7aVar = r7aVar.s) == null || q7aVar == null) {
                return;
            }
            o7aVar.a(q7aVar.getWidth(), q7aVar.getHeight());
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int c;
        r7a r7aVar = this.S;
        if (!r7aVar.M0 && !r7aVar.N.L && r7aVar.Y == null) {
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
        r7a r7aVar = this.S;
        LinearLayout linearLayout = r7aVar.J;
        z2b z2bVar = r7aVar.I;
        TextureView textureView = r7aVar.n;
        UndoView undoView = r7aVar.M;
        u16 u16Var = r7aVar.U;
        FrameLayout frameLayout = r7aVar.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.O) {
            this.O = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = r7aVar.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = r7aVar.H;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = u16Var.a;
        z2bVar.layout(i7, this.L, z2bVar.getMeasuredWidth() + i7, z2bVar.getMeasuredHeight() + this.L);
        int M = (i6 - u16Var.d) - cm.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - cm.M(8.0f);
        undoView.layout(cm.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + cm.M(8.0f) + i7, M2);
        r7aVar.N.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.R) {
            this.R = false;
            if (r7aVar.W) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new y6a(r7aVar, (byte) 8)).start();
            } else {
                j(getHeight() - r7aVar.h0);
                a(0.0f, 350L, null);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        r7a r7aVar = this.S;
        FrameLayout frameLayout = r7aVar.h;
        i3b i3bVar = r7aVar.N;
        z2b z2bVar = r7aVar.I;
        Display defaultDisplay = r7aVar.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        boolean z = point.x > point.y;
        if (r7aVar.V != z || !this.K) {
            boolean z2 = this.K;
            r7aVar.V = z;
            this.K = true;
            b();
            i();
            r7aVar.l0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            i3bVar.a(false);
            if (z2 && !cm.R1() && r7aVar.V == r7aVar.h() && !r7aVar.W) {
                r7aVar.m(true, false);
            }
            if (!r7aVar.g()) {
                r7aVar.d0 = false;
                cm.r(r7aVar.c0);
                r7aVar.l(false, false);
            }
            r7aVar.k(true, false);
            r7aVar.r();
            r7aVar.t();
            invalidate();
        }
        u16 u16Var = r7aVar.U;
        int i3 = u16Var.a;
        int i4 = u16Var.d;
        int i5 = u16Var.b;
        int i6 = (size - i3) - u16Var.c;
        float f = r7aVar.X;
        z2bVar.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), 0);
        r7aVar.J.measure(View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(92.0f), TLObject.FLAG_30));
        r7aVar.M.measure(wz8.f(16.0f, i6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        i3bVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        r7aVar.y.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + z2bVar.getMeasuredHeight() + i5, TLObject.FLAG_30));
        r7aVar.H.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(164.0f) + i4, TLObject.FLAG_30));
        View backButton = z2bVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            r7aVar.k0 = z2bVar.getMeasuredHeight() - backButton.getBottom();
            if (r7aVar.i0 != top || r7aVar.j0 != height + left) {
                r7aVar.i0 = top;
                r7aVar.j0 = height + left;
                invalidate();
            }
        } else if (r7aVar.j0 == 0) {
            r7aVar.j0 = cm.M(29.0f);
            post(new p7a(this, (byte) 0));
        }
        float M = i6 - (cm.M(7.0f) << 1);
        float f2 = r7aVar.w0;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        r7aVar.h0 = Math.max(i5, size2 - ((cm.M(8.0f) + (cm.M(92.0f) + (cm.M(16.0f) + (((cm.M(7.0f) + (z2bVar.getMeasuredHeight() + r7aVar.i0)) - r7aVar.k0) + Math.min(Math.round(M / f2), (int) (size2 * 0.45f)))))) + i4));
        r7aVar.g0 = Math.max(g() + r7aVar.i0, i5);
        this.L = Math.round(cm.X1(f, r10, i5));
        int M2 = cm.M(7.0f) + u16Var.a;
        int M3 = (cm.M(7.0f) + (z2bVar.getMeasuredHeight() + r7aVar.g0)) - r7aVar.k0;
        int round = Math.round(cm.X1(f, M2, 0));
        int round2 = Math.round(cm.X1(f, M3, 0));
        int round3 = Math.round(cm.X1(f, M2 + r8, size));
        int round4 = Math.round(cm.X1(f, M3 + r9, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f3 = r7aVar.w0;
        float f4 = f3 > 0.0f ? f3 : 1.7777778f;
        float min = Math.min(rect.width() / f4, rect.height());
        float max = Math.max(rect.width() / f4, rect.height());
        r7aVar.e0 = min;
        r7aVar.f0 = max;
        float U1 = cm.U1(min, max, r7aVar.a0);
        int round5 = Math.round(U1);
        int round6 = Math.round(U1 * f4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7aVar.n.getLayoutParams();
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
        r7a r7aVar = this.S;
        FrameLayout frameLayout = r7aVar.h;
        TextureView textureView = r7aVar.n;
        if (!r7aVar.M0) {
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
                    float height = (!r7aVar.g() || textureView.getHeight() <= 0) ? 1.0f : r7aVar.e0 / textureView.getHeight();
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
                int height2 = getHeight() - r7aVar.h0;
                if (r7aVar.l0 < 0.0f) {
                    float f2 = f();
                    if (!z || Math.abs(yVelocity) < this.w) {
                        f = 0.0f;
                    } else {
                        f = Math.max(-r4, Math.min(this.x, yVelocity));
                    }
                    if (r7aVar.m0 < 0.0f) {
                        l(-f2, 0.0f, 380.0f);
                    } else {
                        b();
                        int round = Math.round(r7aVar.l0);
                        int round2 = Math.round(f);
                        float f3 = -f2;
                        int round3 = Math.round(f3);
                        OverScroller overScroller = this.r;
                        overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                        if (overScroller.getFinalY() > f3) {
                            if (r7aVar.h0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + r7aVar.U.b) {
                                overScroller.abortAnimation();
                                l(f3, f, 180.0f);
                            }
                        }
                        postOnAnimation(this.s);
                    }
                } else if (!z || (yVelocity <= cm.M(700.0f) && (r7aVar.l0 <= height2 / 3.0f || yVelocity <= (-cm.M(300.0f))))) {
                    a(0.0f, 250L, null);
                } else {
                    r7aVar.dismiss();
                }
            } else if (i2 == 2) {
                if (!z || Math.abs(frameLayout.getTranslationY()) <= cm.M(120.0f)) {
                    frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(i83.f).start();
                } else {
                    r7aVar.m(false, true);
                    r7aVar.a.setRequestedOrientation(-1);
                }
            } else if (i2 == 3) {
                e();
            } else if (z && this.J && h(motionEvent.getY())) {
                r7aVar.dismiss();
            } else if (z && r7aVar.W) {
                r7aVar.k(!r7aVar.q0, true);
            }
            this.I = 0;
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        r7a r7aVar = this.S;
        if (r7aVar.n != null) {
            r7aVar.v();
        }
    }
}
