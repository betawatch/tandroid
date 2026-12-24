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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class iy4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy4(Context context, AttributeSet attributeSet, hz4 hz4Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oj9.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        ey4 C = hz4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                w5c.h(yz6.m("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            bz4 H = hz4Var.H();
            context.getClassLoader();
            ey4 a = H.a(classAttribute);
            a.getClass();
            a.R = id;
            a.S = id;
            a.T = string;
            a.N = hz4Var;
            gy4 gy4Var = hz4Var.w;
            a.O = gy4Var;
            a.Y = true;
            if ((gy4Var == null ? null : gy4Var.a) != null) {
                a.Y = true;
            }
            eg0 eg0Var = new eg0(hz4Var);
            eg0Var.o = true;
            a.Z = this;
            a.J = true;
            eg0Var.f(getId(), a, string);
            if (eg0Var.g) {
                w5c.h("This transaction is already being added to the back stack");
                throw null;
            }
            hz4 hz4Var2 = eg0Var.q;
            if (hz4Var2.w != null && !hz4Var2.J) {
                hz4Var2.z(true);
                eg0 eg0Var2 = hz4Var2.h;
                if (eg0Var2 != null) {
                    eg0Var2.r = false;
                    eg0Var2.d();
                    if (hz4.K(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + hz4Var2.h + " as part of execSingleAction for action " + eg0Var);
                    }
                    hz4Var2.h.e(false, false);
                    hz4Var2.h.a(hz4Var2.L, hz4Var2.M);
                    ArrayList arrayList = hz4Var2.h.a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ey4 ey4Var = ((xz4) obj).b;
                        if (ey4Var != null) {
                            ey4Var.y = false;
                        }
                    }
                    hz4Var2.h = null;
                }
                eg0Var.a(hz4Var2.L, hz4Var2.M);
                hz4Var2.b = true;
                try {
                    hz4Var2.W(hz4Var2.L, hz4Var2.M);
                    hz4Var2.d();
                    hz4Var2.h0();
                    hz4Var2.v();
                    ((HashMap) hz4Var2.c.c).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    hz4Var2.d();
                    throw th;
                }
            }
        }
        ArrayList w = hz4Var.c.w();
        int size2 = w.size();
        while (i < size2) {
            Object obj2 = w.get(i);
            i++;
            ey4 ey4Var2 = ((uz4) obj2).c;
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
        if ((tag instanceof ey4 ? (ey4) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        rqd i;
        windowInsets.getClass();
        rqd h = rqd.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = rqd.h(null, onApplyWindowInsets);
        } else {
            i = m4d.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                m4d.b(getChildAt(i2), i);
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

    public final <F extends ey4> F getFragment() {
        ey4 ey4Var;
        hy4 hy4Var;
        hz4 s;
        View view = this;
        while (true) {
            if (view == null) {
                ey4Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            ey4Var = tag instanceof ey4 ? (ey4) tag : null;
            if (ey4Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (ey4Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    hy4Var = null;
                    break;
                }
                if (context instanceof hy4) {
                    hy4Var = (hy4) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (hy4Var == null) {
                jr4.f(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            s = hy4Var.s();
        } else {
            if (!ey4Var.t()) {
                jr4.i("The Fragment ", ey4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
            s = ey4Var.l();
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
