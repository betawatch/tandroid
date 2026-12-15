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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ft4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft4(Context context, AttributeSet attributeSet, fu4 fu4Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ta9.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        bt4 C = fu4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                irb.b(go4.x("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            zt4 H = fu4Var.H();
            context.getClassLoader();
            bt4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = fu4Var;
            dt4 dt4Var = fu4Var.w;
            a.L = dt4Var;
            a.V = true;
            if ((dt4Var == null ? null : dt4Var.a) != null) {
                a.V = true;
            }
            te0 te0Var = new te0(fu4Var);
            te0Var.o = true;
            a.W = this;
            a.G = true;
            te0Var.f(getId(), a, string);
            if (te0Var.g) {
                irb.b("This transaction is already being added to the back stack");
                throw null;
            }
            fu4 fu4Var2 = te0Var.q;
            if (fu4Var2.w != null && !fu4Var2.J) {
                fu4Var2.z(true);
                te0 te0Var2 = fu4Var2.h;
                if (te0Var2 != null) {
                    te0Var2.r = false;
                    te0Var2.d();
                    if (fu4.K(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + fu4Var2.h + " as part of execSingleAction for action " + te0Var);
                    }
                    fu4Var2.h.e(false, false);
                    fu4Var2.h.a(fu4Var2.L, fu4Var2.M);
                    ArrayList arrayList = fu4Var2.h.a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        bt4 bt4Var = ((vu4) obj).b;
                        if (bt4Var != null) {
                            bt4Var.y = false;
                        }
                    }
                    fu4Var2.h = null;
                }
                te0Var.a(fu4Var2.L, fu4Var2.M);
                fu4Var2.b = true;
                try {
                    fu4Var2.W(fu4Var2.L, fu4Var2.M);
                    fu4Var2.d();
                    fu4Var2.h0();
                    fu4Var2.v();
                    ((HashMap) fu4Var2.c.c).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    fu4Var2.d();
                    throw th;
                }
            }
        }
        ArrayList z = fu4Var.c.z();
        int size2 = z.size();
        while (i < size2) {
            Object obj2 = z.get(i);
            i++;
            bt4 bt4Var2 = ((su4) obj2).c;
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
        if ((tag instanceof bt4 ? (bt4) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        edd i;
        windowInsets.getClass();
        edd h = edd.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = edd.h(null, onApplyWindowInsets);
        } else {
            i = jrc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                jrc.b(getChildAt(i2), i);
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

    public final <F extends bt4> F getFragment() {
        bt4 bt4Var;
        et4 et4Var;
        fu4 t;
        View view = this;
        while (true) {
            if (view == null) {
                bt4Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            bt4Var = tag instanceof bt4 ? (bt4) tag : null;
            if (bt4Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (bt4Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    et4Var = null;
                    break;
                }
                if (context instanceof et4) {
                    et4Var = (et4) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (et4Var == null) {
                im4.h(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            t = et4Var.t();
        } else {
            if (!bt4Var.t()) {
                im4.k("The Fragment ", bt4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
            t = bt4Var.l();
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
