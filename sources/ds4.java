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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ds4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds4(Context context, AttributeSet attributeSet, ct4 ct4Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e79.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        zr4 C = ct4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                knb.g(jg4.y("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            ws4 H = ct4Var.H();
            context.getClassLoader();
            zr4 a = H.a(classAttribute);
            a.getClass();
            a.O = id;
            a.P = id;
            a.Q = string;
            a.K = ct4Var;
            bs4 bs4Var = ct4Var.w;
            a.L = bs4Var;
            a.V = true;
            if ((bs4Var == null ? null : bs4Var.a) != null) {
                a.V = true;
            }
            he0 he0Var = new he0(ct4Var);
            he0Var.o = true;
            a.W = this;
            a.G = true;
            he0Var.f(getId(), a, string);
            if (he0Var.g) {
                knb.g("This transaction is already being added to the back stack");
                throw null;
            }
            ct4 ct4Var2 = he0Var.q;
            if (ct4Var2.w != null && !ct4Var2.J) {
                ct4Var2.z(true);
                he0 he0Var2 = ct4Var2.h;
                if (he0Var2 != null) {
                    he0Var2.r = false;
                    he0Var2.d();
                    if (ct4.K(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + ct4Var2.h + " as part of execSingleAction for action " + he0Var);
                    }
                    ct4Var2.h.e(false, false);
                    ct4Var2.h.a(ct4Var2.L, ct4Var2.M);
                    ArrayList arrayList = ct4Var2.h.a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        zr4 zr4Var = ((st4) obj).b;
                        if (zr4Var != null) {
                            zr4Var.y = false;
                        }
                    }
                    ct4Var2.h = null;
                }
                he0Var.a(ct4Var2.L, ct4Var2.M);
                ct4Var2.b = true;
                try {
                    ct4Var2.W(ct4Var2.L, ct4Var2.M);
                    ct4Var2.d();
                    ct4Var2.h0();
                    ct4Var2.v();
                    ((HashMap) ct4Var2.c.b).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    ct4Var2.d();
                    throw th;
                }
            }
        }
        ArrayList p = ct4Var.c.p();
        int size2 = p.size();
        while (i < size2) {
            Object obj2 = p.get(i);
            i++;
            zr4 zr4Var2 = ((pt4) obj2).c;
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
        if ((tag instanceof zr4 ? (zr4) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        e9d i;
        windowInsets.getClass();
        e9d h = e9d.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = e9d.h(null, onApplyWindowInsets);
        } else {
            i = knc.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                knc.b(getChildAt(i2), i);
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

    public final <F extends zr4> F getFragment() {
        zr4 zr4Var;
        cs4 cs4Var;
        ct4 u;
        View view = this;
        while (true) {
            if (view == null) {
                zr4Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            zr4Var = tag instanceof zr4 ? (zr4) tag : null;
            if (zr4Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (zr4Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    cs4Var = null;
                    break;
                }
                if (context instanceof cs4) {
                    cs4Var = (cs4) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (cs4Var == null) {
                el4.g(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            u = cs4Var.u();
        } else {
            if (!zr4Var.t()) {
                el4.k("The Fragment ", zr4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
            u = zr4Var.l();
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
