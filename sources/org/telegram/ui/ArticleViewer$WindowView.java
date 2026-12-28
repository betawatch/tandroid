package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ArticleViewer$WindowView extends FrameLayout implements tie {
    public int H;
    public int I;
    public int J;
    public boolean K;
    public final /* synthetic */ l L;
    public final Paint a;
    public int b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public VelocityTracker s;
    public float w;
    public float x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArticleViewer$WindowView(l lVar, Activity activity) {
        super(activity);
        this.L = lVar;
        this.a = new Paint();
        this.x = 1.0f;
    }

    public final boolean a(MotionEvent motionEvent) {
        k kVar;
        l lVar = this.L;
        ay ayVar = lVar.O;
        if (lVar.z0 == null && !lVar.Y0 && lVar.T.getVisibility() != 0 && !lVar.T0.w()) {
            if (motionEvent != null && motionEvent.getAction() == 0 && !this.d && !this.c) {
                this.b = motionEvent.getPointerId(0);
                this.c = true;
                this.n = (int) motionEvent.getX();
                this.r = (int) motionEvent.getY();
                VelocityTracker velocityTracker = this.s;
                if (velocityTracker != null) {
                    velocityTracker.clear();
                }
            } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b) {
                if (this.s == null) {
                    this.s = VelocityTracker.obtain();
                }
                int max = Math.max(0, (int) (motionEvent.getX() - this.n));
                int abs = Math.abs(((int) motionEvent.getY()) - this.r);
                this.s.addMovement(motionEvent);
                k kVar2 = lVar.y0[0];
                this.K = kVar2 == null || !kVar2.e() || (lVar.y0[0].e.b(true) && !lVar.y0[0].e.c);
                if ((ayVar == null || !ayVar.L) && this.c && !this.d && max >= nm.d1(true, 0.4f) && Math.abs(max) / 3 > abs && this.K) {
                    b(motionEvent);
                } else if (this.d) {
                    lVar.d = null;
                    lVar.f = null;
                    if (this.e && (kVar = lVar.y0[0]) != null) {
                        kVar.setTranslationX(max);
                    } else if (ayVar != null) {
                        ayVar.M = max / getWidth();
                        ayVar.c.invalidate();
                        ayVar.u();
                        ayVar.r();
                    } else {
                        a aVar = lVar.k0;
                        float f = max;
                        aVar.setTranslationX(f);
                        setInnerTranslationX(f);
                    }
                }
            } else if (motionEvent != null && motionEvent.getPointerId(0) == this.b && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6)) {
                VelocityTracker velocityTracker2 = this.s;
                if (velocityTracker2 == null) {
                    velocityTracker2 = VelocityTracker.obtain();
                    this.s = velocityTracker2;
                }
                velocityTracker2.computeCurrentVelocity(1000);
                float xVelocity = this.s.getXVelocity();
                float yVelocity = this.s.getYVelocity();
                if ((ayVar == null || !ayVar.L) && !this.d && xVelocity >= 3500.0f && xVelocity > Math.abs(yVelocity)) {
                    b(motionEvent);
                }
                if (this.d) {
                    boolean z = this.e;
                    View view = z ? lVar.y0[0] : lVar.k0;
                    float x = (z || ayVar == null) ? view.getX() : ayVar.M * ayVar.c.getWidth();
                    boolean z2 = (x < ((float) view.getMeasuredWidth()) * 0.3f && (xVelocity < 2500.0f || xVelocity < yVelocity)) || !this.K;
                    AnimatorSet animatorSet = new AnimatorSet();
                    Property property = View.TRANSLATION_X;
                    if (!z2) {
                        x = view.getMeasuredWidth() - x;
                        if (this.e) {
                            animatorSet.playTogether(ObjectAnimator.ofFloat(lVar.y0[0], (Property<k, Float>) property, view.getMeasuredWidth()));
                        } else if (ayVar != null) {
                            animatorSet.playTogether(ayVar.l(1.0f));
                        } else {
                            animatorSet.playTogether(ObjectAnimator.ofFloat(lVar.k0, (Property<a, Float>) property, view.getMeasuredWidth()), ObjectAnimator.ofFloat(this, l.i1, view.getMeasuredWidth()));
                        }
                    } else if (this.e) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lVar.y0[0], (Property<k, Float>) property, 0.0f));
                    } else if (ayVar != null) {
                        animatorSet.playTogether(ayVar.l(0.0f));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lVar.k0, (Property<a, Float>) property, 0.0f), ObjectAnimator.ofFloat(this, l.i1, 0.0f));
                    }
                    animatorSet.setDuration(Math.max((int) ((420.0f / view.getMeasuredWidth()) * x), yv7.Y3));
                    animatorSet.setInterpolator(h63.h);
                    animatorSet.addListener(new c(this, z2));
                    animatorSet.start();
                    lVar.Y0 = true;
                } else {
                    this.c = false;
                    this.d = false;
                    this.e = false;
                }
                VelocityTracker velocityTracker3 = this.s;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.s = null;
                }
            } else if (motionEvent == null) {
                this.c = false;
                this.d = false;
                this.e = false;
                VelocityTracker velocityTracker4 = this.s;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.s = null;
                }
                che cheVar = lVar.T0;
                if (cheVar != null && !cheVar.w()) {
                    lVar.T0.e(false);
                }
            }
            if (this.d && this.K) {
                return true;
            }
        }
        return false;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.yl));
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.E6));
        hashSet.add(Integer.valueOf(aje.e6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.G6));
        hashSet.add(Integer.valueOf(aje.Fd));
    }

    public final void b(MotionEvent motionEvent) {
        fv fvVar;
        this.c = false;
        this.d = true;
        this.n = (int) motionEvent.getX();
        l lVar = this.L;
        ArrayList arrayList = lVar.h0;
        if (arrayList.size() <= 1 || ((fvVar = lVar.l0) != null && (fvVar.a0 || fvVar.d0))) {
            this.e = false;
        } else {
            this.e = true;
            this.h = lVar.N0;
            lVar.y0[1].setVisibility(0);
            lVar.y0[1].setAlpha(1.0f);
            lVar.y0[1].setTranslationX(0.0f);
            lVar.y0[0].setBackgroundColor(lVar.O == null ? 0 : lVar.p0.getColor());
            lVar.c0(-1, arrayList.get(arrayList.size() - 2), true);
            if (lVar.k0.indexOfChild(lVar.y0[0]) < lVar.k0.indexOfChild(lVar.y0[1])) {
                int indexOfChild = lVar.k0.indexOfChild(lVar.y0[0]);
                lVar.k0.removeView(lVar.y0[1]);
                lVar.k0.addView(lVar.y0[1], indexOfChild);
            }
        }
        lVar.h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        ArticleViewer$WindowView articleViewer$WindowView;
        Activity activity;
        DisplayCutout displayCutout;
        List<Rect> boundingRects;
        l lVar = this.L;
        if (lVar.O != null) {
            return super.dispatchApplyWindowInsets(windowInsets);
        }
        WindowInsets windowInsets2 = lVar.X;
        lVar.X = windowInsets;
        if ((windowInsets2 == null || !windowInsets2.toString().equals(windowInsets.toString())) && (articleViewer$WindowView = lVar.j0) != null) {
            articleViewer$WindowView.requestLayout();
        }
        if (Build.VERSION.SDK_INT >= 28 && (activity = lVar.P) != null && (displayCutout = activity.getWindow().getDecorView().getRootWindowInsets().getDisplayCutout()) != null && (boundingRects = displayCutout.getBoundingRects()) != null && !boundingRects.isEmpty()) {
            lVar.Y = boundingRects.get(0).height() != 0;
        }
        return super.dispatchApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        l lVar = this.L;
        if (lVar.X != null || this.H == 0 || this.J == 0) {
            return;
        }
        int alpha = (int) (lVar.j0.getAlpha() * 255.0f);
        Paint paint = this.a;
        paint.setAlpha(alpha);
        int i2 = this.y;
        if (i2 == 0 && (i = this.I) == 0) {
            canvas.drawRect(i2, i, i2 + this.H, i + this.J, paint);
        } else {
            canvas.drawRect(i2 - getTranslationX(), this.I, (this.y + this.H) - getTranslationX(), this.I + this.J, paint);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        l lVar = this.L;
        boolean isFocused = lVar.l0.c0.isFocused();
        fv fvVar = lVar.l0;
        if (isFocused) {
            fvVar.c0.clearFocus();
            nm.x1(lVar.l0.c0);
            return true;
        }
        if (fvVar.f0.isFocused()) {
            lVar.l0.f0.clearFocus();
            nm.x1(lVar.l0.f0);
            return true;
        }
        if (lVar.s0) {
            nm.x1(this);
            return true;
        }
        k kVar = lVar.y0[0];
        if (kVar == null || !kVar.e() || lVar.y0[0].getWebView() == null || !lVar.y0[0].getWebView().canGoBack()) {
            lVar.l(true, false);
            return true;
        }
        lVar.y0[0].getWebView().goBack();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k kVar;
        ArrayList arrayList;
        l lVar = this.L;
        if (lVar.V0.n) {
            motionEvent.offsetLocation(-lVar.k0.getX(), -lVar.k0.getY());
            return lVar.V0.h(motionEvent);
        }
        nhe m = lVar.T0.m(getContext());
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(-lVar.k0.getX(), -lVar.k0.getY());
        if (!lVar.T0.w() || !lVar.T0.m(getContext()).onTouchEvent(obtain)) {
            if (m.b(motionEvent)) {
                k[] kVarArr = lVar.y0;
                if (kVarArr == null || (kVar = kVarArr[0]) == null || !kVar.e() || (arrayList = lVar.h0) == null || arrayList.size() > 1) {
                    motionEvent.setAction(3);
                } else {
                    motionEvent.setAction(1);
                }
            }
            if (motionEvent.getAction() != 0 || !lVar.T0.w() || (motionEvent.getY() >= lVar.k0.getTop() && motionEvent.getY() <= lVar.k0.getBottom())) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (lVar.T0.m(getContext()).onTouchEvent(obtain)) {
                return super.dispatchTouchEvent(motionEvent);
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int measuredWidth = getMeasuredWidth();
        int i = (int) this.w;
        int save = canvas.save();
        canvas.clipRect(i, 0, measuredWidth, getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        if (i != 0) {
            l lVar = this.L;
            if (view == lVar.k0) {
                float f = measuredWidth - i;
                float min = Math.min(0.8f, f / measuredWidth);
                if (min < 0.0f) {
                    min = 0.0f;
                }
                lVar.r0.setColor(((int) (min * 153.0f)) << 24);
                canvas.drawRect(0.0f, 0.0f, i, getHeight(), lVar.r0);
                float max = Math.max(0.0f, Math.min(f / nm.M(20.0f), 1.0f));
                Drawable drawable = lVar.q0;
                drawable.setBounds(i - drawable.getIntrinsicWidth(), view.getTop(), i, view.getBottom());
                lVar.q0.setAlpha((int) (max * 255.0f));
                lVar.q0.draw(canvas);
            }
        }
        return drawChild;
    }

    @Override // android.view.View
    public float getAlpha() {
        return this.x;
    }

    public float getInnerTranslationX() {
        return this.w;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L.a0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l lVar = this.L;
        lVar.a0 = false;
        VideoPlayerHolderBase videoPlayerHolderBase = lVar.x;
        if (videoPlayerHolderBase != null) {
            videoPlayerHolderBase.release(null);
            lVar.x = null;
        }
        lVar.y = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        l lVar = this.L;
        Paint paint = lVar.B0;
        if (lVar.O == null) {
            int measuredWidth = getMeasuredWidth();
            float f2 = measuredWidth;
            float measuredHeight = getMeasuredHeight();
            canvas.drawRect(this.w, 0.0f, f2, measuredHeight, lVar.p0);
            WindowInsets windowInsets = lVar.X;
            if (windowInsets != null) {
                canvas.drawRect(this.w, 0.0f, f2, windowInsets.getSystemWindowInsetTop(), paint);
                if (lVar.Y) {
                    int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
                    if (systemWindowInsetLeft != 0) {
                        canvas.drawRect(0.0f, 0.0f, systemWindowInsetLeft, measuredHeight, paint);
                    }
                    if (windowInsets.getSystemWindowInsetRight() != 0) {
                        f = f2;
                        canvas.drawRect(measuredWidth - r0, 0.0f, f, measuredHeight, paint);
                        canvas.drawRect(0.0f, r9 - windowInsets.getStableInsetBottom(), f, measuredHeight, lVar.C0);
                    }
                }
                f = f2;
                canvas.drawRect(0.0f, r9 - windowInsets.getStableInsetBottom(), f, measuredHeight, lVar.C0);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return a(motionEvent) || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        l lVar = this.L;
        int i7 = 0;
        if (lVar.S0 != i6) {
            int i8 = 0;
            while (true) {
                k[] kVarArr = lVar.y0;
                if (i8 >= kVarArr.length) {
                    break;
                }
                Iterator it = kVarArr[i8].c.n.entrySet().iterator();
                while (it.hasNext()) {
                    ((Map.Entry) it.next()).setValue(-1);
                }
                i8++;
            }
            lVar.S0 = i6;
        }
        WindowInsets windowInsets = lVar.X;
        if (windowInsets != null) {
            int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
            if (windowInsets.getSystemWindowInsetRight() != 0) {
                this.y = i6 - this.H;
                this.I = 0;
            } else if (windowInsets.getSystemWindowInsetLeft() != 0) {
                this.y = 0;
                this.I = 0;
            } else {
                this.y = 0;
                this.I = (i4 - i2) - this.J;
            }
            i5 = windowInsets.getSystemWindowInsetTop();
            i7 = systemWindowInsetLeft;
        } else {
            i5 = 0;
        }
        a aVar = lVar.k0;
        aVar.layout(i7, i5, aVar.getMeasuredWidth() + i7, lVar.k0.getMeasuredHeight() + i5);
        FrameLayout frameLayout = lVar.T;
        frameLayout.layout(i7, i5, frameLayout.getMeasuredWidth() + i7, lVar.T.getMeasuredHeight() + i5);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        l lVar = this.L;
        if (lVar.X != null) {
            setMeasuredDimension(size, size2);
            WindowInsets windowInsets = lVar.X;
            if (nm.y) {
                int i3 = nm.q.y;
                if (size2 > i3) {
                    size2 = i3;
                }
                size2 += nm.m;
            }
            int systemWindowInsetBottom = size2 - windowInsets.getSystemWindowInsetBottom();
            size -= windowInsets.getSystemWindowInsetLeft() + windowInsets.getSystemWindowInsetRight();
            if (windowInsets.getSystemWindowInsetRight() != 0) {
                this.H = windowInsets.getSystemWindowInsetRight();
                this.J = systemWindowInsetBottom;
            } else if (windowInsets.getSystemWindowInsetLeft() != 0) {
                this.H = windowInsets.getSystemWindowInsetLeft();
                this.J = systemWindowInsetBottom;
            } else {
                this.H = size;
                this.J = windowInsets.getStableInsetBottom();
            }
            size2 = systemWindowInsetBottom - windowInsets.getSystemWindowInsetTop();
        } else {
            setMeasuredDimension(size, size2);
        }
        if (lVar.O == null) {
            lVar.s0 = size2 < nm.q.y - nm.M(100.0f);
        }
        lVar.k0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        lVar.T.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return a(motionEvent) || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        a(null);
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        l lVar = this.L;
        int i = (int) (255.0f * f);
        lVar.p0.setAlpha(i);
        lVar.B0.setAlpha(i);
        this.x = f;
        z86 z86Var = lVar.Z0;
        if (z86Var != null) {
            z86Var.b(lVar.Z && f == 1.0f && this.w == 0.0f);
        }
        invalidate();
    }

    public void setInnerTranslationX(float f) {
        this.w = f;
        l lVar = this.L;
        z86 z86Var = lVar.Z0;
        if (z86Var != null) {
            z86Var.b(lVar.Z && this.x == 1.0f && f == 0.0f);
        }
        invalidate();
    }

    @Override // tie
    public final void updateColors() {
        qx qxVar;
        iz0 iz0Var;
        hz0 hz0Var;
        Paint paint;
        k kVar;
        k kVar2;
        k[] kVarArr;
        int i;
        lx lxVar;
        HashSet hashSet = l.g1;
        l lVar = this.L;
        ay ayVar = lVar.O;
        try {
            int v0 = aje.v0(null, aje.yl, false);
            k[] kVarArr2 = lVar.y0;
            if (kVarArr2 != null) {
                int i2 = 0;
                while (true) {
                    kVarArr = lVar.y0;
                    if (i2 >= kVarArr.length) {
                        break;
                    }
                    k kVar3 = kVarArr[i2];
                    if (kVar3 != null && (i = kVar3.H) != v0) {
                        if (kVar3.x == i) {
                            kVar3.x = v0;
                        }
                        if (kVar3.y == i) {
                            kVar3.y = v0;
                        }
                        kVar3.H = v0;
                        if (kVar3.n && (lxVar = kVar3.r) != null) {
                            lxVar.b(nm.B(v0) <= 0.721f, false);
                        }
                    }
                    i2++;
                }
                kVarArr2 = kVarArr;
            }
            fv fvVar = lVar.l0;
            if (fvVar != null) {
                fvVar.setMenuColors((kVarArr2 == null || (kVar2 = kVarArr2[0]) == null || !fna.q0) ? v0 : kVar2.getBackgroundColor());
                fv fvVar2 = lVar.l0;
                k[] kVarArr3 = lVar.y0;
                fvVar2.d((kVarArr3 == null || (kVar = kVarArr3[0]) == null || !fna.q0) ? v0 : kVar.getActionBarColor(), false);
            }
            Paint paint2 = lVar.p0;
            if (paint2 != null) {
                paint2.setColor(v0);
            }
            if (lVar.D0 && (paint = lVar.C0) != null) {
                paint.setColor(ayVar == null ? aje.v0(null, aje.U6, true) : aje.v0(null, aje.U6, false));
            }
            if (ayVar != null && (iz0Var = ayVar.e) != null && (hz0Var = iz0Var.b) != null) {
                nm.r3(hz0Var, ayVar.f());
            }
            if (lVar.p0 != null && l.v1 != null) {
                l.e0(lVar);
            }
            if (lVar.y0 != null) {
                int i3 = 0;
                while (true) {
                    k[] kVarArr4 = lVar.y0;
                    if (i3 >= kVarArr4.length) {
                        break;
                    }
                    k kVar4 = kVarArr4[i3];
                    if (kVar4 != null && (qxVar = kVar4.b) != null) {
                        for (int i4 = 0; i4 < qxVar.getChildCount(); i4++) {
                            View childAt = qxVar.getChildAt(i4);
                            if ((childAt instanceof dx) && ((dx) childAt).e != null) {
                                ((dx) childAt).e.invalidate();
                            }
                            childAt.invalidate();
                        }
                    }
                    i3++;
                }
            }
            ArticleViewer$WindowView articleViewer$WindowView = lVar.j0;
            if (articleViewer$WindowView != null) {
                articleViewer$WindowView.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
