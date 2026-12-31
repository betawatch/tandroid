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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ActionBarPopupWindow$ActionBarPopupWindowLayout extends FrameLayout {
    public final HashMap H;
    public int I;
    public int J;
    public final Rect K;
    public n8 L;
    public float M;
    public final no8 N;
    public final ScrollView O;
    public final nve P;
    public int Q;
    public Drawable R;
    public boolean S;
    public View T;
    public o8 U;
    public Rect V;
    Path W;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public m8 e;
    public float f;
    public float h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public boolean x;
    public ArrayList y;

    public ActionBarPopupWindow$ActionBarPopupWindowLayout(int i, int i2, wue wueVar, Context context) {
        super(context);
        this.f = 1.0f;
        this.h = 1.0f;
        this.n = false;
        this.r = ws7.d4;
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
            setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        }
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.getPadding(rect);
            bwe.h(ave.A8, wueVar, this);
        }
        setWillNotDraw(false);
        if ((i2 & 2) > 0) {
            this.w = true;
        }
        if ((i2 & 1) > 0) {
            no8 no8Var = new no8(context, wueVar);
            this.N = no8Var;
            addView(no8Var, g2i.c(-2.0f, -2));
        }
        if ((i2 & 4) == 0) {
            try {
                ScrollView scrollView = new ScrollView(context);
                this.O = scrollView;
                scrollView.getViewTreeObserver().addOnScrollChangedListener(new j8(this));
                scrollView.setVerticalScrollBarEnabled(false);
                no8 no8Var2 = this.N;
                if (no8Var2 != null) {
                    no8Var2.addView(scrollView, g2i.e(-2, -2, this.w ? 80 : 48));
                } else {
                    addView(scrollView, g2i.c(-2.0f, -2));
                }
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        nve nveVar = new nve(b, context, this);
        this.P = nveVar;
        nveVar.setOrientation(1);
        ScrollView scrollView2 = this.O;
        if (scrollView2 != null) {
            scrollView2.addView(nveVar, new FrameLayout.LayoutParams(-2, -2));
            return;
        }
        no8 no8Var3 = this.N;
        if (no8Var3 != null) {
            no8Var3.addView(nveVar, g2i.e(-2, -2, this.w ? 80 : 48));
        } else {
            addView(nveVar, g2i.c(-2.0f, -2));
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
        FrameLayout.LayoutParams e = g2i.e(-2, -2, this.w ? 80 : 48);
        this.N.addView(view, e);
        return r2.getChildCount() - 1;
    }

    public final void c() {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31);
        nve nveVar = this.P;
        nveVar.measure(makeMeasureSpec, makeMeasureSpec);
        nveVar.getMeasuredHeight();
    }

    public final void d() {
        this.P.removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        nve nveVar;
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
        no8 no8Var = this.N;
        float f3 = 16.0f;
        float f4 = 1.0f;
        if (z2) {
            setTranslationX((1.0f - this.f) * getMeasuredWidth());
            View view = this.T;
            if (view != null) {
                view.setTranslationX((1.0f - this.f) * getMeasuredWidth());
                this.T.setAlpha(1.0f - no8Var.b);
                float f5 = (-(this.T.getMeasuredHeight() - pm.M(16.0f))) * no8Var.b;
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
                nveVar = this.P;
                i = 1;
                if (i10 >= nveVar.getChildCount()) {
                    z = false;
                    break;
                } else {
                    if ((nveVar.getChildAt(i10) instanceof l8) && nveVar.getChildAt(i10).getVisibility() == 0) {
                        z = true;
                        break;
                    }
                    i10++;
                }
            }
            int i11 = 0;
            while (i11 < 2 && (i11 != i || scrollY >= (-pm.M(f3)))) {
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
                    i4 = ws7.d4;
                    i2 = i11;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, f6, measuredWidth, measuredHeight, i12, 31);
                    i7 = 0;
                }
                this.R.setAlpha(i7 != 0 ? this.r : i4);
                if (this.w) {
                    int measuredHeight2 = getMeasuredHeight();
                    rect2 = pm.Q;
                    i8 = 0;
                    rect2.set(0, (int) ((f2 - this.h) * measuredHeight2), (int) (getMeasuredWidth() * this.f), measuredHeight2);
                } else {
                    if (scrollY > (-pm.M(f))) {
                        int measuredHeight3 = (int) (getMeasuredHeight() * this.h);
                        if (i2 == 0) {
                            if (no8Var == null || !no8Var.U) {
                                rect2 = pm.Q;
                                int M = (scrollView == null ? 0 : -scrollView.getScrollY()) + (this.I != i5 ? pm.M(f2) : 0);
                                int measuredWidth2 = (int) (getMeasuredWidth() * this.f);
                                if (this.I != i5) {
                                    measuredHeight3 = Math.min(measuredHeight3, pm.M(f) + scrollY);
                                }
                                rect2.set(0, M, measuredWidth2, measuredHeight3);
                            } else {
                                rect2 = pm.Q;
                                int measuredWidth3 = getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f));
                                int M2 = (scrollView == null ? 0 : -scrollView.getScrollY()) + (this.I != i5 ? pm.M(f2) : 0);
                                int measuredWidth4 = getMeasuredWidth();
                                if (this.I != i5) {
                                    measuredHeight3 = Math.min(measuredHeight3, pm.M(f) + scrollY);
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
                        } else if (no8Var == null || !no8Var.U) {
                            rect2 = pm.Q;
                            rect2.set(0, scrollY2, (int) (getMeasuredWidth() * this.f), measuredHeight3);
                        } else {
                            rect2 = pm.Q;
                            rect2.set(getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f)), scrollY2, getMeasuredWidth(), measuredHeight3);
                        }
                    } else if (no8Var == null || !no8Var.U) {
                        rect2 = pm.Q;
                        i8 = 0;
                        rect2.set(0, this.I < 0 ? 0 : -pm.M(f), (int) (getMeasuredWidth() * this.f), (int) (getMeasuredHeight() * this.h));
                    } else {
                        rect2 = pm.Q;
                        rect2.set(getMeasuredWidth() - ((int) (getMeasuredWidth() * this.f)), this.I < 0 ? 0 : -pm.M(f), getMeasuredWidth(), (int) (getMeasuredHeight() * this.h));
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
                    pm.a2(this.V, rect2, this.M, rect2);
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
                    RectF rectF = pm.P;
                    rectF.set(this.R.getBounds());
                    rectF.inset(pm.M(8.0f), pm.M(8.0f));
                    Path path = this.W;
                    if (path == null) {
                        this.W = new Path();
                    } else {
                        path.rewind();
                    }
                    this.W.addRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
                    canvas2.clipPath(this.W);
                    for (int i15 = i8; i15 < nveVar.getChildCount(); i15++) {
                        if ((nveVar.getChildAt(i15) instanceof l8) && nveVar.getChildAt(i15).getVisibility() == 0) {
                            canvas2.save();
                            l8 l8Var = (l8) nveVar.getChildAt(i15);
                            float f7 = 0.0f;
                            View view2 = l8Var;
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
                            l8Var.draw(canvas2);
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
        Rect rect5 = pm.Q;
        canvas.saveLayerAlpha(rect5.left, rect5.top, rect5.right, rect5.bottom, (int) (f10 * 255.0f), 31);
        float f11 = (this.M * 0.5f) + 0.5f;
        canvas.scale(f11, f11, rect5.right, rect5.top);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        m8 m8Var = this.e;
        if (m8Var != null) {
            m8Var.n(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e(View view) {
        if (this.x) {
            AnimatorSet animatorSet = new AnimatorSet();
            byte b = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, view.isEnabled() ? 1.0f : 0.5f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, pm.M(this.w ? 6.0f : -6.0f), 0.0f));
            animatorSet.setDuration(180L);
            animatorSet.addListener(new k8(this, animatorSet, view, b));
            animatorSet.setInterpolator(o8.n);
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
        nve nveVar = this.P;
        int childCount = nveVar.getChildCount();
        View view = null;
        View view2 = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = nveVar.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if (view == null) {
                    view = childAt;
                }
                view2 = childAt;
            }
        }
        boolean z = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = nveVar.getChildAt(i2);
            if (childAt2.getVisibility() == 0) {
                Object tag = childAt2.getTag(R.id.object_tag);
                if (childAt2 instanceof c8) {
                    ((c8) childAt2).o(childAt2 == view || z, childAt2 == view2);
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

    public no8 getSwipeBack() {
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
        no8 no8Var = this.N;
        if (no8Var != null) {
            no8Var.c(!this.n);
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
            n8 n8Var = this.L;
            if (n8Var != null) {
                n8Var.c();
            }
        }
    }

    public void setBackScaleY(float f) {
        if (this.h != f) {
            this.h = f;
            if (this.x && this.a) {
                int measuredHeight = getMeasuredHeight() - pm.M(16.0f);
                boolean z = this.w;
                HashMap hashMap = this.H;
                nve nveVar = this.P;
                if (z) {
                    for (int i = this.s; i >= 0; i--) {
                        View childAt = nveVar.getChildAt(i);
                        if (childAt != null && childAt.getVisibility() == 0 && !(childAt instanceof l8)) {
                            if (((Integer) hashMap.get(childAt)) != null) {
                                if (qp8.C(32.0f, pm.M(48.0f) * r5.intValue(), measuredHeight) > measuredHeight * f) {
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
                        View childAt2 = nveVar.getChildAt(i3);
                        if (childAt2.getVisibility() == 0) {
                            int measuredHeight2 = childAt2.getMeasuredHeight() + i2;
                            if (i3 >= this.s) {
                                if (((Integer) hashMap.get(childAt2)) != null && measuredHeight2 - pm.M(24.0f) > measuredHeight * f) {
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
            n8 n8Var = this.L;
            if (n8Var != null) {
                n8Var.c();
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

    public void setDispatchKeyEventListener(m8 m8Var) {
        this.e = m8Var;
    }

    public void setEdgeRowsInset(int i) {
        int i2;
        nve nveVar = this.P;
        int childCount = nveVar.getChildCount();
        View view = null;
        int i3 = 0;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = nveVar.getChildAt(i4);
            if (childAt instanceof c8) {
                ((c8) childAt).e(0, 0);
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
            int i5 = view instanceof c8 ? i : 0;
            int i6 = view2 instanceof c8 ? i : 0;
            int i7 = i - i5;
            i2 = i - i6;
            if (view != view2) {
                if (i5 > 0) {
                    ((c8) view).e(i5, 0);
                }
                if (i6 > 0) {
                    ((c8) view2).e(0, i6);
                }
            } else if (i5 > 0 || i6 > 0) {
                ((c8) view).e(i5, i6);
            }
            i3 = i7;
        }
        nveVar.setPadding(nveVar.getPaddingLeft(), i3, nveVar.getPaddingRight(), i2);
        no8 no8Var = this.N;
        if (no8Var != null) {
            for (int i8 = 1; i8 < no8Var.getChildCount(); i8++) {
                if (no8Var.getChildAt(i8) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) no8Var.getChildAt(i8)).setEdgeRowsInset(i);
                }
            }
        }
    }

    public void setFitItems(boolean z) {
        this.S = z;
    }

    public void setOnSizeChangedListener(n8 n8Var) {
        this.L = n8Var;
    }

    public void setParentWindow(o8 o8Var) {
        this.U = o8Var;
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
        nve nveVar = this.P;
        int childCount = nveVar.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = nveVar.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != childCount - 1) {
                i3 = 0;
            }
            childAt.setBackground(ave.W(i, i4, i3));
            i2++;
        }
    }

    public ActionBarPopupWindow$ActionBarPopupWindowLayout(Context context, wue wueVar) {
        this(R.drawable.popup_fixed_alert2, 0, wueVar, context);
    }
}
