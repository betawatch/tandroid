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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class by4 extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by4(Context context, AttributeSet attributeSet, az4 az4Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ji9.b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        xx4 C = az4Var.C(id);
        if (classAttribute != null && C == null) {
            if (id == -1) {
                ujd.b(cz6.n("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            uy4 H = az4Var.H();
            context.getClassLoader();
            xx4 a = H.a(classAttribute);
            a.getClass();
            a.R = id;
            a.S = id;
            a.T = string;
            a.N = az4Var;
            zx4 zx4Var = az4Var.w;
            a.O = zx4Var;
            a.Y = true;
            if ((zx4Var == null ? null : zx4Var.a) != null) {
                a.Y = true;
            }
            cg0 cg0Var = new cg0(az4Var);
            cg0Var.o = true;
            a.Z = this;
            a.J = true;
            cg0Var.f(getId(), a, string);
            if (cg0Var.g) {
                ujd.b("This transaction is already being added to the back stack");
                throw null;
            }
            az4 az4Var2 = cg0Var.q;
            if (az4Var2.w != null && !az4Var2.J) {
                az4Var2.z(true);
                cg0 cg0Var2 = az4Var2.h;
                if (cg0Var2 != null) {
                    cg0Var2.r = false;
                    cg0Var2.d();
                    if (az4.K(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + az4Var2.h + " as part of execSingleAction for action " + cg0Var);
                    }
                    az4Var2.h.e(false, false);
                    az4Var2.h.a(az4Var2.L, az4Var2.M);
                    ArrayList arrayList = az4Var2.h.a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        xx4 xx4Var = ((qz4) obj).b;
                        if (xx4Var != null) {
                            xx4Var.y = false;
                        }
                    }
                    az4Var2.h = null;
                }
                cg0Var.a(az4Var2.L, az4Var2.M);
                az4Var2.b = true;
                try {
                    az4Var2.W(az4Var2.L, az4Var2.M);
                    az4Var2.d();
                    az4Var2.h0();
                    az4Var2.v();
                    ((HashMap) az4Var2.c.c).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    az4Var2.d();
                    throw th;
                }
            }
        }
        ArrayList r = az4Var.c.r();
        int size2 = r.size();
        while (i < size2) {
            Object obj2 = r.get(i);
            i++;
            xx4 xx4Var2 = ((nz4) obj2).c;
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
        if ((tag instanceof xx4 ? (xx4) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        h8f i;
        windowInsets.getClass();
        h8f h = h8f.h(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.getClass();
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            onApplyWindowInsets.getClass();
            i = h8f.h(null, onApplyWindowInsets);
        } else {
            i = dme.i(this, h);
        }
        if (!i.a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                dme.b(getChildAt(i2), i);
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

    public final <F extends xx4> F getFragment() {
        xx4 xx4Var;
        ay4 ay4Var;
        az4 t;
        View view = this;
        while (true) {
            if (view == null) {
                xx4Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            xx4Var = tag instanceof xx4 ? (xx4) tag : null;
            if (xx4Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (xx4Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    ay4Var = null;
                    break;
                }
                if (context instanceof ay4) {
                    ay4Var = (ay4) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (ay4Var == null) {
                zq4.e(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            t = ay4Var.t();
        } else {
            if (!xx4Var.t()) {
                zq4.i("The Fragment ", xx4Var, " that owns View ", this, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
                return null;
            }
            t = xx4Var.l();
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
