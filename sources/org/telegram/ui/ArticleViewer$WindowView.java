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
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ArticleViewer$WindowView extends FrameLayout implements c6c {
    public int H;
    public int I;
    public int J;
    public boolean K;
    public final /* synthetic */ o L;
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
    public ArticleViewer$WindowView(o oVar, Activity activity) {
        super(activity);
        this.L = oVar;
        this.a = new Paint();
        this.x = 1.0f;
    }

    public final boolean a(MotionEvent motionEvent) {
        m mVar;
        o oVar = this.L;
        rx rxVar = oVar.O;
        if (oVar.z0 == null && !oVar.Y0 && oVar.T.getVisibility() != 0 && !oVar.T0.w()) {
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
                m mVar2 = oVar.y0[0];
                this.K = mVar2 == null || !mVar2.e() || (oVar.y0[0].e.b(true) && !oVar.y0[0].e.c);
                if ((rxVar == null || !rxVar.L) && this.c && !this.d && max >= cm.c1(true, 0.4f) && Math.abs(max) / 3 > abs && this.K) {
                    b(motionEvent);
                } else if (this.d) {
                    oVar.d = null;
                    oVar.f = null;
                    if (this.e && (mVar = oVar.y0[0]) != null) {
                        mVar.setTranslationX(max);
                    } else if (rxVar != null) {
                        rxVar.M = max / getWidth();
                        rxVar.c.invalidate();
                        rxVar.u();
                        rxVar.r();
                    } else {
                        a aVar = oVar.k0;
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
                if ((rxVar == null || !rxVar.L) && !this.d && xVelocity >= 3500.0f && xVelocity > Math.abs(yVelocity)) {
                    b(motionEvent);
                }
                if (this.d) {
                    boolean z = this.e;
                    View view = z ? oVar.y0[0] : oVar.k0;
                    float x = (z || rxVar == null) ? view.getX() : rxVar.M * rxVar.c.getWidth();
                    boolean z2 = (x < ((float) view.getMeasuredWidth()) * 0.3f && (xVelocity < 2500.0f || xVelocity < yVelocity)) || !this.K;
                    AnimatorSet animatorSet = new AnimatorSet();
                    Property property = View.TRANSLATION_X;
                    if (!z2) {
                        x = view.getMeasuredWidth() - x;
                        if (this.e) {
                            animatorSet.playTogether(ObjectAnimator.ofFloat(oVar.y0[0], (Property<m, Float>) property, view.getMeasuredWidth()));
                        } else if (rxVar != null) {
                            animatorSet.playTogether(rxVar.l(1.0f));
                        } else {
                            animatorSet.playTogether(ObjectAnimator.ofFloat(oVar.k0, (Property<a, Float>) property, view.getMeasuredWidth()), ObjectAnimator.ofFloat(this, o.i1, view.getMeasuredWidth()));
                        }
                    } else if (this.e) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(oVar.y0[0], (Property<m, Float>) property, 0.0f));
                    } else if (rxVar != null) {
                        animatorSet.playTogether(rxVar.l(0.0f));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(oVar.k0, (Property<a, Float>) property, 0.0f), ObjectAnimator.ofFloat(this, o.i1, 0.0f));
                    }
                    animatorSet.setDuration(Math.max((int) ((420.0f / view.getMeasuredWidth()) * x), v18.Y3));
                    animatorSet.setInterpolator(i83.h);
                    animatorSet.addListener(new n(this, z2));
                    animatorSet.start();
                    oVar.Y0 = true;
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
                k4c k4cVar = oVar.T0;
                if (k4cVar != null && !k4cVar.w()) {
                    oVar.T0.e(false);
                }
            }
            if (this.d && this.K) {
                return true;
            }
        }
        return false;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.yl));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.E6));
        hashSet.add(Integer.valueOf(j6c.e6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.G6));
        hashSet.add(Integer.valueOf(j6c.Fd));
    }

    public final void b(MotionEvent motionEvent) {
        vu vuVar;
        this.c = false;
        this.d = true;
        this.n = (int) motionEvent.getX();
        o oVar = this.L;
        ArrayList arrayList = oVar.h0;
        if (arrayList.size() <= 1 || ((vuVar = oVar.l0) != null && (vuVar.a0 || vuVar.d0))) {
            this.e = false;
        } else {
            this.e = true;
            this.h = oVar.N0;
            oVar.y0[1].setVisibility(0);
            oVar.y0[1].setAlpha(1.0f);
            oVar.y0[1].setTranslationX(0.0f);
            oVar.y0[0].setBackgroundColor(oVar.O == null ? 0 : oVar.p0.getColor());
            oVar.c0(-1, arrayList.get(arrayList.size() - 2), true);
            if (oVar.k0.indexOfChild(oVar.y0[0]) < oVar.k0.indexOfChild(oVar.y0[1])) {
                int indexOfChild = oVar.k0.indexOfChild(oVar.y0[0]);
                oVar.k0.removeView(oVar.y0[1]);
                oVar.k0.addView(oVar.y0[1], indexOfChild);
            }
        }
        oVar.h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        ArticleViewer$WindowView articleViewer$WindowView;
        Activity activity;
        DisplayCutout displayCutout;
        List<Rect> boundingRects;
        o oVar = this.L;
        if (oVar.O != null) {
            return super.dispatchApplyWindowInsets(windowInsets);
        }
        WindowInsets windowInsets2 = oVar.X;
        oVar.X = windowInsets;
        if ((windowInsets2 == null || !windowInsets2.toString().equals(windowInsets.toString())) && (articleViewer$WindowView = oVar.j0) != null) {
            articleViewer$WindowView.requestLayout();
        }
        if (Build.VERSION.SDK_INT >= 28 && (activity = oVar.P) != null && (displayCutout = activity.getWindow().getDecorView().getRootWindowInsets().getDisplayCutout()) != null && (boundingRects = displayCutout.getBoundingRects()) != null && !boundingRects.isEmpty()) {
            oVar.Y = boundingRects.get(0).height() != 0;
        }
        return super.dispatchApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        o oVar = this.L;
        if (oVar.X != null || this.H == 0 || this.J == 0) {
            return;
        }
        int alpha = (int) (oVar.j0.getAlpha() * 255.0f);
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
        o oVar = this.L;
        boolean isFocused = oVar.l0.c0.isFocused();
        vu vuVar = oVar.l0;
        if (isFocused) {
            vuVar.c0.clearFocus();
            cm.w1(oVar.l0.c0);
            return true;
        }
        if (vuVar.f0.isFocused()) {
            oVar.l0.f0.clearFocus();
            cm.w1(oVar.l0.f0);
            return true;
        }
        if (oVar.s0) {
            cm.w1(this);
            return true;
        }
        m mVar = oVar.y0[0];
        if (mVar == null || !mVar.e() || oVar.y0[0].getWebView() == null || !oVar.y0[0].getWebView().canGoBack()) {
            oVar.l(true, false);
            return true;
        }
        oVar.y0[0].getWebView().goBack();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        m mVar;
        ArrayList arrayList;
        o oVar = this.L;
        if (oVar.V0.n) {
            motionEvent.offsetLocation(-oVar.k0.getX(), -oVar.k0.getY());
            return oVar.V0.h(motionEvent);
        }
        v4c m = oVar.T0.m(getContext());
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(-oVar.k0.getX(), -oVar.k0.getY());
        if (!oVar.T0.w() || !oVar.T0.m(getContext()).onTouchEvent(obtain)) {
            if (m.b(motionEvent)) {
                m[] mVarArr = oVar.y0;
                if (mVarArr == null || (mVar = mVarArr[0]) == null || !mVar.e() || (arrayList = oVar.h0) == null || arrayList.size() > 1) {
                    motionEvent.setAction(3);
                } else {
                    motionEvent.setAction(1);
                }
            }
            if (motionEvent.getAction() != 0 || !oVar.T0.w() || (motionEvent.getY() >= oVar.k0.getTop() && motionEvent.getY() <= oVar.k0.getBottom())) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (oVar.T0.m(getContext()).onTouchEvent(obtain)) {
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
            o oVar = this.L;
            if (view == oVar.k0) {
                float f = measuredWidth - i;
                float min = Math.min(0.8f, f / measuredWidth);
                if (min < 0.0f) {
                    min = 0.0f;
                }
                oVar.r0.setColor(((int) (min * 153.0f)) << 24);
                canvas.drawRect(0.0f, 0.0f, i, getHeight(), oVar.r0);
                float max = Math.max(0.0f, Math.min(f / cm.M(20.0f), 1.0f));
                Drawable drawable = oVar.q0;
                drawable.setBounds(i - drawable.getIntrinsicWidth(), view.getTop(), i, view.getBottom());
                oVar.q0.setAlpha((int) (max * 255.0f));
                oVar.q0.draw(canvas);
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
        o oVar = this.L;
        oVar.a0 = false;
        VideoPlayerHolderBase videoPlayerHolderBase = oVar.x;
        if (videoPlayerHolderBase != null) {
            videoPlayerHolderBase.release(null);
            oVar.x = null;
        }
        oVar.y = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        o oVar = this.L;
        Paint paint = oVar.B0;
        if (oVar.O == null) {
            int measuredWidth = getMeasuredWidth();
            float f2 = measuredWidth;
            float measuredHeight = getMeasuredHeight();
            canvas.drawRect(this.w, 0.0f, f2, measuredHeight, oVar.p0);
            WindowInsets windowInsets = oVar.X;
            if (windowInsets != null) {
                canvas.drawRect(this.w, 0.0f, f2, windowInsets.getSystemWindowInsetTop(), paint);
                if (oVar.Y) {
                    int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
                    if (systemWindowInsetLeft != 0) {
                        canvas.drawRect(0.0f, 0.0f, systemWindowInsetLeft, measuredHeight, paint);
                    }
                    if (windowInsets.getSystemWindowInsetRight() != 0) {
                        f = f2;
                        canvas.drawRect(measuredWidth - r0, 0.0f, f, measuredHeight, paint);
                        canvas.drawRect(0.0f, r9 - windowInsets.getStableInsetBottom(), f, measuredHeight, oVar.C0);
                    }
                }
                f = f2;
                canvas.drawRect(0.0f, r9 - windowInsets.getStableInsetBottom(), f, measuredHeight, oVar.C0);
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
        o oVar = this.L;
        int i7 = 0;
        if (oVar.S0 != i6) {
            int i8 = 0;
            while (true) {
                m[] mVarArr = oVar.y0;
                if (i8 >= mVarArr.length) {
                    break;
                }
                Iterator it = mVarArr[i8].c.n.entrySet().iterator();
                while (it.hasNext()) {
                    ((Map.Entry) it.next()).setValue(-1);
                }
                i8++;
            }
            oVar.S0 = i6;
        }
        WindowInsets windowInsets = oVar.X;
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
        a aVar = oVar.k0;
        aVar.layout(i7, i5, aVar.getMeasuredWidth() + i7, oVar.k0.getMeasuredHeight() + i5);
        FrameLayout frameLayout = oVar.T;
        frameLayout.layout(i7, i5, frameLayout.getMeasuredWidth() + i7, oVar.T.getMeasuredHeight() + i5);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        o oVar = this.L;
        if (oVar.X != null) {
            setMeasuredDimension(size, size2);
            WindowInsets windowInsets = oVar.X;
            if (cm.y) {
                int i3 = cm.q.y;
                if (size2 > i3) {
                    size2 = i3;
                }
                size2 += cm.m;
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
        if (oVar.O == null) {
            oVar.s0 = size2 < cm.q.y - cm.M(100.0f);
        }
        oVar.k0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        oVar.T.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
        o oVar = this.L;
        int i = (int) (255.0f * f);
        oVar.p0.setAlpha(i);
        oVar.B0.setAlpha(i);
        this.x = f;
        ae6 ae6Var = oVar.Z0;
        if (ae6Var != null) {
            ae6Var.b(oVar.Z && f == 1.0f && this.w == 0.0f);
        }
        invalidate();
    }

    public void setInnerTranslationX(float f) {
        this.w = f;
        o oVar = this.L;
        ae6 ae6Var = oVar.Z0;
        if (ae6Var != null) {
            ae6Var.b(oVar.Z && this.x == 1.0f && f == 0.0f);
        }
        invalidate();
    }

    @Override // c6c
    public final void updateColors() {
        gx gxVar;
        pz0 pz0Var;
        oz0 oz0Var;
        Paint paint;
        m mVar;
        m mVar2;
        m[] mVarArr;
        int i;
        bx bxVar;
        HashSet hashSet = o.g1;
        o oVar = this.L;
        rx rxVar = oVar.O;
        try {
            int v0 = j6c.v0(null, j6c.yl, false);
            m[] mVarArr2 = oVar.y0;
            if (mVarArr2 != null) {
                int i2 = 0;
                while (true) {
                    mVarArr = oVar.y0;
                    if (i2 >= mVarArr.length) {
                        break;
                    }
                    m mVar3 = mVarArr[i2];
                    if (mVar3 != null && (i = mVar3.H) != v0) {
                        if (mVar3.x == i) {
                            mVar3.x = v0;
                        }
                        if (mVar3.y == i) {
                            mVar3.y = v0;
                        }
                        mVar3.H = v0;
                        if (mVar3.n && (bxVar = mVar3.r) != null) {
                            bxVar.b(cm.B(v0) <= 0.721f, false);
                        }
                    }
                    i2++;
                }
                mVarArr2 = mVarArr;
            }
            vu vuVar = oVar.l0;
            if (vuVar != null) {
                vuVar.setMenuColors((mVarArr2 == null || (mVar2 = mVarArr2[0]) == null || !hwa.r0) ? v0 : mVar2.getBackgroundColor());
                vu vuVar2 = oVar.l0;
                m[] mVarArr3 = oVar.y0;
                vuVar2.d((mVarArr3 == null || (mVar = mVarArr3[0]) == null || !hwa.r0) ? v0 : mVar.getActionBarColor(), false);
            }
            Paint paint2 = oVar.p0;
            if (paint2 != null) {
                paint2.setColor(v0);
            }
            if (oVar.D0 && (paint = oVar.C0) != null) {
                paint.setColor(rxVar == null ? j6c.v0(null, j6c.U6, true) : j6c.v0(null, j6c.U6, false));
            }
            if (rxVar != null && (pz0Var = rxVar.e) != null && (oz0Var = pz0Var.b) != null) {
                cm.p3(oz0Var, rxVar.f());
            }
            if (oVar.p0 != null && o.v1 != null) {
                o.e0(oVar);
            }
            if (oVar.y0 != null) {
                int i3 = 0;
                while (true) {
                    m[] mVarArr4 = oVar.y0;
                    if (i3 >= mVarArr4.length) {
                        break;
                    }
                    m mVar4 = mVarArr4[i3];
                    if (mVar4 != null && (gxVar = mVar4.b) != null) {
                        for (int i4 = 0; i4 < gxVar.getChildCount(); i4++) {
                            View childAt = gxVar.getChildAt(i4);
                            if ((childAt instanceof tw) && ((tw) childAt).e != null) {
                                ((tw) childAt).e.invalidate();
                            }
                            childAt.invalidate();
                        }
                    }
                    i3++;
                }
            }
            ArticleViewer$WindowView articleViewer$WindowView = oVar.j0;
            if (articleViewer$WindowView != null) {
                articleViewer$WindowView.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
