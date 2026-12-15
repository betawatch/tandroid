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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ht4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht4(Context context, AttributeSet attributeSet, hu4 hu4Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wa9.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        dt4 C = hu4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                prb.b(io4.x("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            bu4 H = hu4Var.H();
            context.getClassLoader();
            dt4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = hu4Var;
            ft4 ft4Var = hu4Var.w;
            a.L = ft4Var;
            a.V = true;
            if ((ft4Var == null ? null : ft4Var.a) != null) {
                a.V = true;
            }
            te0 te0Var = new te0(hu4Var);
            te0Var.o = true;
            a.W = this;
            a.G = true;
            te0Var.f(getId(), a, string);
            if (te0Var.g) {
                prb.b("This transaction is already being added to the back stack");
                throw null;
            }
            hu4 hu4Var2 = te0Var.q;
            if (hu4Var2.w != null && !hu4Var2.J) {
                hu4Var2.z(true);
                te0 te0Var2 = hu4Var2.h;
                if (te0Var2 != null) {
                    te0Var2.r = false;
                    te0Var2.d();
                    if (hu4.K(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + hu4Var2.h + " as part of execSingleAction for action " + te0Var);
                    }
                    hu4Var2.h.e(false, false);
                    hu4Var2.h.a(hu4Var2.L, hu4Var2.M);
                    ArrayList arrayList = hu4Var2.h.a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        dt4 dt4Var = ((xu4) obj).b;
                        if (dt4Var != null) {
                            dt4Var.y = false;
                        }
                    }
                    hu4Var2.h = null;
                }
                te0Var.a(hu4Var2.L, hu4Var2.M);
                hu4Var2.b = true;
                try {
                    hu4Var2.W(hu4Var2.L, hu4Var2.M);
                    hu4Var2.d();
                    hu4Var2.h0();
                    hu4Var2.v();
                    ((HashMap) hu4Var2.c.c).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    hu4Var2.d();
                    throw th;
                }
            }
        }
        ArrayList z = hu4Var.c.z();
        int size2 = z.size();
        while (i < size2) {
            Object obj2 = z.get(i);
            i++;
            dt4 dt4Var2 = ((uu4) obj2).c;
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
        if ((tag instanceof dt4 ? (dt4) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        ndd i;
        windowInsets.getClass();
        ndd h = ndd.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = ndd.h(null, onApplyWindowInsets);
        } else {
            i = rrc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                rrc.b(getChildAt(i2), i);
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

    public final <F extends dt4> F getFragment() {
        dt4 dt4Var;
        gt4 gt4Var;
        hu4 t;
        View view = this;
        while (true) {
            if (view == null) {
                dt4Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            dt4Var = tag instanceof dt4 ? (dt4) tag : null;
            if (dt4Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (dt4Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    gt4Var = null;
                    break;
                }
                if (context instanceof gt4) {
                    gt4Var = (gt4) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (gt4Var == null) {
                km4.h(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            t = gt4Var.t();
        } else {
            if (!dt4Var.t()) {
                km4.k("The Fragment ", dt4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
            t = dt4Var.l();
        }
        return (F) t.C(getId());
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
