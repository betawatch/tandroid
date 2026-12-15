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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class it4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it4(Context context, AttributeSet attributeSet, iu4 iu4Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xa9.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        et4 C = iu4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                trb.b(jo4.x("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            cu4 H = iu4Var.H();
            context.getClassLoader();
            et4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = iu4Var;
            gt4 gt4Var = iu4Var.w;
            a.L = gt4Var;
            a.V = true;
            if ((gt4Var == null ? null : gt4Var.a) != null) {
                a.V = true;
            }
            te0 te0Var = new te0(iu4Var);
            te0Var.o = true;
            a.W = this;
            a.G = true;
            te0Var.f(getId(), a, string);
            if (te0Var.g) {
                trb.b("This transaction is already being added to the back stack");
                throw null;
            }
            iu4 iu4Var2 = te0Var.q;
            if (iu4Var2.w != null && !iu4Var2.J) {
                iu4Var2.z(true);
                te0 te0Var2 = iu4Var2.h;
                if (te0Var2 != null) {
                    te0Var2.r = false;
                    te0Var2.d();
                    if (iu4.K(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + iu4Var2.h + " as part of execSingleAction for action " + te0Var);
                    }
                    iu4Var2.h.e(false, false);
                    iu4Var2.h.a(iu4Var2.L, iu4Var2.M);
                    ArrayList arrayList = iu4Var2.h.a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        et4 et4Var = ((yu4) obj).b;
                        if (et4Var != null) {
                            et4Var.y = false;
                        }
                    }
                    iu4Var2.h = null;
                }
                te0Var.a(iu4Var2.L, iu4Var2.M);
                iu4Var2.b = true;
                try {
                    iu4Var2.W(iu4Var2.L, iu4Var2.M);
                    iu4Var2.d();
                    iu4Var2.h0();
                    iu4Var2.v();
                    ((HashMap) iu4Var2.c.c).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    iu4Var2.d();
                    throw th;
                }
            }
        }
        ArrayList z = iu4Var.c.z();
        int size2 = z.size();
        while (i < size2) {
            Object obj2 = z.get(i);
            i++;
            et4 et4Var2 = ((vu4) obj2).c;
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
        if ((tag instanceof et4 ? (et4) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        pdd i;
        windowInsets.getClass();
        pdd h = pdd.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = pdd.h(null, onApplyWindowInsets);
        } else {
            i = trc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                trc.b(getChildAt(i2), i);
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

    public final <F extends et4> F getFragment() {
        et4 et4Var;
        ht4 ht4Var;
        iu4 t;
        View view = this;
        while (true) {
            if (view == null) {
                et4Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            et4Var = tag instanceof et4 ? (et4) tag : null;
            if (et4Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (et4Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    ht4Var = null;
                    break;
                }
                if (context instanceof ht4) {
                    ht4Var = (ht4) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (ht4Var == null) {
                lm4.h(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            t = ht4Var.t();
        } else {
            if (!et4Var.t()) {
                lm4.k("The Fragment ", et4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
            t = et4Var.l();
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
