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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ss4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss4(Context context, AttributeSet attributeSet, st4 st4Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s99.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        os4 C = st4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                xpb.d(ah4.y("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            mt4 H = st4Var.H();
            context.getClassLoader();
            os4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = st4Var;
            qs4 qs4Var = st4Var.w;
            a.L = qs4Var;
            a.V = true;
            if ((qs4Var == null ? null : qs4Var.a) != null) {
                a.V = true;
            }
            se0 se0Var = new se0(st4Var);
            se0Var.o = true;
            a.W = this;
            a.G = true;
            se0Var.f(getId(), a, string);
            if (se0Var.g) {
                xpb.d("This transaction is already being added to the back stack");
                throw null;
            }
            st4 st4Var2 = se0Var.q;
            if (st4Var2.w != null && !st4Var2.J) {
                st4Var2.z(true);
                se0 se0Var2 = st4Var2.h;
                if (se0Var2 != null) {
                    se0Var2.r = false;
                    se0Var2.d();
                    if (st4.K(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + st4Var2.h + " as part of execSingleAction for action " + se0Var);
                    }
                    st4Var2.h.e(false, false);
                    st4Var2.h.a(st4Var2.L, st4Var2.M);
                    ArrayList arrayList = st4Var2.h.a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        os4 os4Var = ((iu4) obj).b;
                        if (os4Var != null) {
                            os4Var.y = false;
                        }
                    }
                    st4Var2.h = null;
                }
                se0Var.a(st4Var2.L, st4Var2.M);
                st4Var2.b = true;
                try {
                    st4Var2.W(st4Var2.L, st4Var2.M);
                    st4Var2.d();
                    st4Var2.h0();
                    st4Var2.v();
                    ((HashMap) st4Var2.c.c).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    st4Var2.d();
                    throw th;
                }
            }
        }
        ArrayList x = st4Var.c.x();
        int size2 = x.size();
        while (i < size2) {
            Object obj2 = x.get(i);
            i++;
            os4 os4Var2 = ((fu4) obj2).c;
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
        if ((tag instanceof os4 ? (os4) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        kbd i;
        windowInsets.getClass();
        kbd h = kbd.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = kbd.h(null, onApplyWindowInsets);
        } else {
            i = qpc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                qpc.b(getChildAt(i2), i);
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

    public final <F extends os4> F getFragment() {
        os4 os4Var;
        rs4 rs4Var;
        st4 s;
        View view = this;
        while (true) {
            if (view == null) {
                os4Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            os4Var = tag instanceof os4 ? (os4) tag : null;
            if (os4Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (os4Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    rs4Var = null;
                    break;
                }
                if (context instanceof rs4) {
                    rs4Var = (rs4) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (rs4Var == null) {
                ul4.g(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            s = rs4Var.s();
        } else {
            if (!os4Var.t()) {
                ul4.k("The Fragment ", os4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
            s = os4Var.l();
        }
        return (F) s.C(getId());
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
