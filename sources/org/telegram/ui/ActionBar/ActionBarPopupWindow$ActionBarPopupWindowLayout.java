package org.telegram.ui.ActionBar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ActionBarPopupWindow$ActionBarPopupWindowLayout extends FrameLayout {
    public final HashMap H;
    public int I;
    public int J;
    public final Rect K;
    public l8 L;
    public float M;
    public final tr8 N;
    public final ScrollView O;
    public final oje P;
    public int Q;
    public Drawable R;
    public boolean S;
    public View T;
    public m8 U;
    public Rect V;
    Path W;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public k8 e;
    public float f;
    public float h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public boolean x;
    public ArrayList y;

    public ActionBarPopupWindow$ActionBarPopupWindowLayout(int i, int i2, wie wieVar, Context context) {
        super(context);
        this.f = 1.0f;
        this.h = 1.0f;
        this.n = false;
        this.r = yv7.d4;
        this.s = 0;
        byte b = 1;
        this.x = true;
        this.H = new HashMap();
        this.I = -1000000;
        this.J = -1000000;
        Rect rect = new Rect();
        this.K = rect;
        this.M = 1.0f;
        this.Q = -1;
        if (i != 0) {
            this.R = getResources().getDrawable(i).mutate();
            setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        }
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.getPadding(rect);
            cke.h(aje.A8, wieVar, this);
        }
        setWillNotDraw(false);
        if ((i2 & 2) > 0) {
            this.w = true;
        }
        if ((i2 & 1) > 0) {
            tr8 tr8Var = new tr8(context, wieVar);
            this.N = tr8Var;
            addView(tr8Var, nqh.c(-2.0f, -2));
        }
        if ((i2 & 4) == 0) {
            try {
                ScrollView scrollView = new ScrollView(context);
                this.O = scrollView;
                scrollView.getViewTreeObserver().addOnScrollChangedListener(new h8(this));
                scrollView.setVerticalScrollBarEnabled(false);
                tr8 tr8Var2 = this.N;
                if (tr8Var2 != null) {
                    tr8Var2.addView(scrollView, nqh.e(-2, -2, this.w ? 80 : 48));
                } else {
                    addView(scrollView, nqh.c(-2.0f, -2));
                }
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        oje ojeVar = new oje(b, context, this);
        this.P = ojeVar;
        ojeVar.setOrientation(1);
        ScrollView scrollView2 = this.O;
        if (scrollView2 != null) {
            scrollView2.addView(ojeVar, new FrameLayout.LayoutParams(-2, -2));
            return;
        }
        tr8 tr8Var3 = this.N;
        if (tr8Var3 != null) {
            tr8Var3.addView(ojeVar, nqh.e(-2, -2, this.w ? 80 : 48));
        } else {
            addView(ojeVar, nqh.c(-2.0f, -2));
        }
    }

    public final void a(View view, LinearLayout.LayoutParams layoutParams) {
        this.P.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        this.P.addView(view);
    }

    public final int b(View view) {
        FrameLayout.LayoutParams e = nqh.e(-2, -2, this.w ? 80 : 48);
        this.N.addView(view, e);
        return r2.getChildCount() - 1;
    }

    public final void c() {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31);
        oje ojeVar = this.P;
        ojeVar.measure(makeMeasureSpec, makeMeasureSpec);
        ojeVar.getMeasuredHeight();
    }

    public final void d() {
        this.P.removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        oje ojeVar;
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        float f2;
        Canvas canvas2;
        int i6;
        Rect rect;
        int i7;
        Rect rect2;
        int i8;
        boolean z2 = this.c;
        tr8 tr8Var = this.N;
        float f3 = 16.0f;
        float f4 = 1.0f;
        if (z2) {
            setTranslationX((1.0f - this.f) * getMeasuredWidth());
            View view = this.T;
            if (view != null) {
                view.setTranslationX((1.0f - this.f) * getMeasuredWidth());
                this.T.setAlpha(1.0f - tr8Var.b);
                float f5 = (-(this.T.getMeasuredHeight() - nm.M(16.0f))) * tr8Var.b;
                this.T.setTranslationY(f5);
                setTranslationY(f5);
            }
        }
        if (this.d) {
            setTranslationY((1.0f - this.h) * getMeasuredHeight());
        }
        if (this.R != null) {
            int i9 = this.I;
            ScrollView scrollView = this.O;
            int scrollY = i9 - (scrollView == null ? 0 : scrollView.getScrollY());
            int scrollY2 = this.J - (scrollView == null ? 0 : scrollView.getScrollY());
            int i10 = 0;
            while (true) {
                ojeVar = this.P;
                i = 1;
                if (i10 >= ojeVar.getChildCount()) {
                    z = false;
                    break;
                } else {
                    if ((ojeVar.getChildAt(i10) instanceof j8) && ojeVar.getChildAt(i10).getVisibility() == 0) {
                        z = true;
                        break;
                    }
                    i10++;
                }
            }
            int i11 = 0;
            while (i11 < 2 && (i11 != i || scrollY >= (-nm.M(f3)))) {
                int saveCount = canvas.getSaveCount();
                Rect rect3 = this.K;
                if (!z || this.r == 255) {
                    i2 = i11;
                    i3 = i;
                    i4 = 255;
                    i5 = -1000000;
                    f = f3;
                    f2 = f4;
                    canvas2 = canvas;
                    i6 = saveCount;
                    rect = rect3;
                    if (this.I != -1000000) {
                        canvas2.save();
                        canvas2.clipRect(0, rect.top, getMeasuredWidth(), getMeasuredHeight());
                    }
                    i7 = i3;
                } else {
                    float f6 = rect3.top;
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    int i12 = this.r;
                    f = f3;
                    i6 = saveCount;
                    f2 = f4;
                    rect = rect3;
                    i5 = -1000000;
                    i3 = 1;
                    i4 = yv7.d4;
                    i2 = i11;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, f6, measuredWidth, measuredHeight, i12, 31);
                    i7 = 0;
                }
                this.R.setAlpha(i7 != 0 ? this.r : i4);
                if (this.w) {
                    int measuredHeight2 = getMeasuredHeight();
                    rect2 = nm.Q;
                    i8 = 0;
                    rect2.set(0, (int) ((f2 - this.h) * measuredHeight2), (int) (getMeasuredWidth() * this.f), measuredHeight2);
                } else {
                    if (scrollY > (-nm.M(f))) {
                        int measuredHeight3 = (int) (getMeasuredHeight() * this.h);
                        if (i2 == 0) {
                            if (tr8Var == null || !tr8Var.U) {
                                rect2 = nm.Q;
                                int M = (scrollView == null ? 0 : -scrollView.getScrollY()) + (this.I != i5 ? nm.M(f2) : 0);
                                int measuredWidth2 = (int) (getMeasuredWidth() * this.f);
                                if (this.I != i5) {
                                    measuredHeight3 = Math.min(measuredHeight3, nm.M(f) + scrollY);
                                }
                                rect2.set(0, M, measuredWidth2, measuredHeight3);
                            } else {
                                rect2 = nm.Q;
                                int measuredWidth3 = getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f));
                                int M2 = (scrollView == null ? 0 : -scrollView.getScrollY()) + (this.I != i5 ? nm.M(f2) : 0);
                                int measuredWidth4 = getMeasuredWidth();
                                if (this.I != i5) {
                                    measuredHeight3 = Math.min(measuredHeight3, nm.M(f) + scrollY);
                                }
                                rect2.set(measuredWidth3, M2, measuredWidth4, measuredHeight3);
                            }
                        } else if (measuredHeight3 < scrollY2) {
                            if (this.I != i5) {
                                canvas2.restore();
                            }
                            i11 = i2 + 1;
                            i = i3;
                            f3 = f;
                            f4 = f2;
                        } else if (tr8Var == null || !tr8Var.U) {
                            rect2 = nm.Q;
                            rect2.set(0, scrollY2, (int) (getMeasuredWidth() * this.f), measuredHeight3);
                        } else {
                            rect2 = nm.Q;
                            rect2.set(getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f)), scrollY2, getMeasuredWidth(), measuredHeight3);
                        }
                    } else if (tr8Var == null || !tr8Var.U) {
                        rect2 = nm.Q;
                        i8 = 0;
                        rect2.set(0, this.I < 0 ? 0 : -nm.M(f), (int) (getMeasuredWidth() * this.f), (int) (getMeasuredHeight() * this.h));
                    } else {
                        rect2 = nm.Q;
                        rect2.set(getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f)), this.I < 0 ? 0 : -nm.M(f), getMeasuredWidth(), (int) (getMeasuredHeight() * this.h));
                    }
                    i8 = 0;
                }
                if (this.M != f2) {
                    Rect rect4 = this.V;
                    if (rect4 == null) {
                        rect4 = new Rect();
                        this.V = rect4;
                    }
                    int i13 = rect2.right;
                    int i14 = rect2.top;
                    rect4.set(i13, i14, i13, i14);
                    nm.a2(this.V, rect2, this.M, rect2);
                }
                this.R.setBounds(rect2);
                this.R.draw(canvas2);
                if (this.b) {
                    rect2.left += rect.left;
                    rect2.top += rect.top;
                    rect2.right -= rect.right;
                    rect2.bottom -= rect.bottom;
                    canvas2.clipRect(rect2);
                }
                if (z) {
                    canvas2.save();
                    RectF rectF = nm.P;
                    rectF.set(this.R.getBounds());
                    rectF.inset(nm.M(8.0f), nm.M(8.0f));
                    Path path = this.W;
                    if (path == null) {
                        this.W = new Path();
                    } else {
                        path.rewind();
                    }
                    this.W.addRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), Path.Direction.CW);
                    canvas2.clipPath(this.W);
                    for (int i15 = i8; i15 < ojeVar.getChildCount(); i15++) {
                        if ((ojeVar.getChildAt(i15) instanceof j8) && ojeVar.getChildAt(i15).getVisibility() == 0) {
                            canvas2.save();
                            j8 j8Var = (j8) ojeVar.getChildAt(i15);
                            float f7 = 0.0f;
                            View view2 = j8Var;
                            float f8 = 0.0f;
                            while (view2 != this) {
                                f7 += view2.getX();
                                f8 += view2.getY();
                                view2 = (View) view2.getParent();
                                if (view2 == null) {
                                    break;
                                }
                            }
                            canvas2.translate(f7, (f8 * (scrollView == null ? f2 : scrollView.getScaleY())) - (scrollView == null ? i8 : scrollView.getScrollY()));
                            j8Var.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                    canvas2.restore();
                }
                canvas2.restoreToCount(i6);
                i11 = i2 + 1;
                i = i3;
                f3 = f;
                f4 = f2;
            }
        }
        float f9 = f4;
        float f10 = this.M;
        if (f10 == f9) {
            super.dispatchDraw(canvas);
            return;
        }
        Rect rect5 = nm.Q;
        canvas.saveLayerAlpha(rect5.left, rect5.top, rect5.right, rect5.bottom, (int) (f10 * 255.0f), 31);
        float f11 = (this.M * 0.5f) + 0.5f;
        canvas.scale(f11, f11, rect5.right, rect5.top);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        k8 k8Var = this.e;
        if (k8Var != null) {
            k8Var.n(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e(View view) {
        if (this.x) {
            AnimatorSet animatorSet = new AnimatorSet();
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, view.isEnabled() ? 1.0f : 0.5f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, nm.M(this.w ? 6.0f : -6.0f), 0.0f));
            animatorSet.setDuration(180L);
            animatorSet.addListener(new i8(this, animatorSet, view, b));
            animatorSet.setInterpolator(m8.n);
            animatorSet.start();
            ArrayList arrayList = this.y;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.y = arrayList;
            }
            arrayList.add(animatorSet);
        }
    }

    public final void f() {
        oje ojeVar = this.P;
        int childCount = ojeVar.getChildCount();
        View view = null;
        View view2 = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = ojeVar.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if (view == null) {
                    view = childAt;
                }
                view2 = childAt;
            }
        }
        boolean z = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = ojeVar.getChildAt(i2);
            if (childAt2.getVisibility() == 0) {
                Object tag = childAt2.getTag(R.id.object_tag);
                if (childAt2 instanceof a8) {
                    ((a8) childAt2).o(childAt2 == view || z, childAt2 == view2);
                }
                z = tag != null;
            }
        }
    }

    public int getBackAlpha() {
        return this.r;
    }

    public float getBackScaleX() {
        return this.f;
    }

    public float getBackScaleY() {
        return this.h;
    }

    public int getBackgroundColor() {
        return this.Q;
    }

    public Drawable getBackgroundDrawable() {
        return this.R;
    }

    public int getItemsCount() {
        return this.P.getChildCount();
    }

    public Rect getPadding() {
        return this.K;
    }

    public tr8 getSwipeBack() {
        return this.N;
    }

    public int getViewsCount() {
        return this.P.getChildCount();
    }

    public int getVisibleHeight() {
        return (int) (getMeasuredHeight() * this.h);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        tr8 tr8Var = this.N;
        if (tr8Var != null) {
            tr8Var.c(!this.n);
        }
    }

    public void setAnimationEnabled(boolean z) {
        this.x = z;
    }

    public void setBackAlpha(int i) {
        if (this.r != i) {
            invalidate();
        }
        this.r = i;
    }

    public void setBackScaleX(float f) {
        if (this.f != f) {
            this.f = f;
            invalidate();
            l8 l8Var = this.L;
            if (l8Var != null) {
                l8Var.d();
            }
        }
    }

    public void setBackScaleY(float f) {
        if (this.h != f) {
            this.h = f;
            if (this.x && this.a) {
                int measuredHeight = getMeasuredHeight() - nm.M(16.0f);
                boolean z = this.w;
                HashMap hashMap = this.H;
                oje ojeVar = this.P;
                if (z) {
                    for (int i = this.s; i >= 0; i--) {
                        View childAt = ojeVar.getChildAt(i);
                        if (childAt != null && childAt.getVisibility() == 0 && !(childAt instanceof j8)) {
                            if (((Integer) hashMap.get(childAt)) != null) {
                                if (vs8.C(32.0f, nm.M(48.0f) * r5.intValue(), measuredHeight) > measuredHeight * f) {
                                    break;
                                }
                            }
                            this.s = i - 1;
                            e(childAt);
                        }
                    }
                } else {
                    int itemsCount = getItemsCount();
                    int i2 = 0;
                    for (int i3 = 0; i3 < itemsCount; i3++) {
                        View childAt2 = ojeVar.getChildAt(i3);
                        if (childAt2.getVisibility() == 0) {
                            int measuredHeight2 = childAt2.getMeasuredHeight() + i2;
                            if (i3 >= this.s) {
                                if (((Integer) hashMap.get(childAt2)) != null && measuredHeight2 - nm.M(24.0f) > measuredHeight * f) {
                                    break;
                                }
                                this.s = i3 + 1;
                                e(childAt2);
                            }
                            i2 = measuredHeight2;
                        }
                    }
                }
            }
            invalidate();
            l8 l8Var = this.L;
            if (l8Var != null) {
                l8Var.d();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Drawable drawable;
        if (this.Q == i || (drawable = this.R) == null) {
            return;
        }
        this.Q = i;
        drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        this.Q = -1;
        this.R = drawable;
        Rect rect = this.K;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
    }

    public void setDispatchKeyEventListener(k8 k8Var) {
        this.e = k8Var;
    }

    public void setEdgeRowsInset(int i) {
        int i2;
        oje ojeVar = this.P;
        int childCount = ojeVar.getChildCount();
        View view = null;
        int i3 = 0;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = ojeVar.getChildAt(i4);
            if (childAt instanceof a8) {
                ((a8) childAt).e(0, 0);
            }
            if (childAt.getVisibility() != 8) {
                if (view == null) {
                    view = childAt;
                }
                view2 = childAt;
            }
        }
        if (i <= 0 || view == null) {
            i2 = 0;
        } else {
            int i5 = view instanceof a8 ? i : 0;
            int i6 = view2 instanceof a8 ? i : 0;
            int i7 = i - i5;
            i2 = i - i6;
            if (view != view2) {
                if (i5 > 0) {
                    ((a8) view).e(i5, 0);
                }
                if (i6 > 0) {
                    ((a8) view2).e(0, i6);
                }
            } else if (i5 > 0 || i6 > 0) {
                ((a8) view).e(i5, i6);
            }
            i3 = i7;
        }
        ojeVar.setPadding(ojeVar.getPaddingLeft(), i3, ojeVar.getPaddingRight(), i2);
        tr8 tr8Var = this.N;
        if (tr8Var != null) {
            for (int i8 = 1; i8 < tr8Var.getChildCount(); i8++) {
                if (tr8Var.getChildAt(i8) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) tr8Var.getChildAt(i8)).setEdgeRowsInset(i);
                }
            }
        }
    }

    public void setFitItems(boolean z) {
        this.S = z;
    }

    public void setOnSizeChangedListener(l8 l8Var) {
        this.L = l8Var;
    }

    public void setParentWindow(m8 m8Var) {
        this.U = m8Var;
    }

    public void setReactionsTransitionProgress(float f) {
        this.M = f;
        invalidate();
    }

    public void setShownFromBottom(boolean z) {
        this.w = z;
    }

    public void setSwipeBackForegroundColor(int i) {
        getSwipeBack().setForegroundColor(i);
    }

    public void setTopView(View view) {
        this.T = view;
    }

    public void setupRadialSelectors(int i) {
        oje ojeVar = this.P;
        int childCount = ojeVar.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = ojeVar.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != childCount - 1) {
                i3 = 0;
            }
            childAt.setBackground(aje.W(i, i4, i3));
            i2++;
        }
    }

    public ActionBarPopupWindow$ActionBarPopupWindowLayout(Context context, wie wieVar) {
        this(R.drawable.popup_fixed_alert2, 0, wieVar, context);
    }
}
