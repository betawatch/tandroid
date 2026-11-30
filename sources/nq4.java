// default package

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nq4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq4(Context context, AttributeSet attributeSet, mr4 mr4Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i59.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        jq4 C = mr4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                llb.g(uv6.o("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            gr4 H = mr4Var.H();
            context.getClassLoader();
            jq4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = mr4Var;
            lq4 lq4Var = mr4Var.w;
            a.L = lq4Var;
            a.V = true;
            if ((lq4Var == null ? null : lq4Var.a) != null) {
                a.V = true;
            }
            kd0 kd0Var = new kd0(mr4Var);
            kd0Var.o = true;
            a.W = this;
            a.G = true;
            kd0Var.f(getId(), a, string);
            if (kd0Var.g) {
                llb.g("This transaction is already being added to the back stack");
                throw null;
            }
            mr4 mr4Var2 = kd0Var.q;
            if (mr4Var2.w != null && !mr4Var2.J) {
                mr4Var2.z(true);
                kd0 kd0Var2 = mr4Var2.h;
                if (kd0Var2 != null) {
                    kd0Var2.r = false;
                    kd0Var2.d();
                    if (mr4.K(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + mr4Var2.h + " as part of execSingleAction for action " + kd0Var);
                    }
                    mr4Var2.h.e(false, false);
                    mr4Var2.h.a(mr4Var2.L, mr4Var2.M);
                    ArrayList arrayList = mr4Var2.h.a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        jq4 jq4Var = ((cs4) obj).b;
                        if (jq4Var != null) {
                            jq4Var.y = false;
                        }
                    }
                    mr4Var2.h = null;
                }
                kd0Var.a(mr4Var2.L, mr4Var2.M);
                mr4Var2.b = true;
                try {
                    mr4Var2.W(mr4Var2.L, mr4Var2.M);
                    mr4Var2.d();
                    mr4Var2.h0();
                    mr4Var2.v();
                    ((HashMap) mr4Var2.c.b).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    mr4Var2.d();
                    throw th;
                }
            }
        }
        ArrayList s = mr4Var.c.s();
        int size2 = s.size();
        while (i < size2) {
            Object obj2 = s.get(i);
            i++;
            jq4 jq4Var2 = ((zr4) obj2).c;
            getId();
        }
    }

    public final void a(View view) {
        if (this.b.contains(view)) {
            this.a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof jq4 ? (jq4) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        a7d i;
        windowInsets.getClass();
        a7d h = a7d.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = a7d.h(null, onApplyWindowInsets);
        } else {
            i = hlc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                hlc.b(getChildAt(i2), i);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.d) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.d) {
            ArrayList arrayList = this.a;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        this.b.remove(view);
        if (this.a.remove(view)) {
            this.d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends jq4> F getFragment() {
        jq4 jq4Var;
        mq4 mq4Var;
        mr4 u;
        View view = this;
        while (true) {
            if (view == null) {
                jq4Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            jq4Var = tag instanceof jq4 ? (jq4) tag : null;
            if (jq4Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (jq4Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    mq4Var = null;
                    break;
                }
                if (context instanceof mq4) {
                    mq4Var = (mq4) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (mq4Var == null) {
                oj4.g(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            u = mq4Var.u();
        } else {
            if (!jq4Var.t()) {
                oj4.j("The Fragment ", jq4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
            u = jq4Var.l();
        }
        return (F) u.C(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        view.getClass();
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.d = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.c = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.b.add(view);
        }
        super.startViewTransition(view);
    }
}
