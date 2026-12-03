// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class d3c implements w67 {
    public c67 a;
    public g67 b;
    public final /* synthetic */ Toolbar c;

    public d3c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // w67
    public final boolean b(vjb vjbVar) {
        return false;
    }

    @Override // w67
    public final boolean c() {
        return false;
    }

    @Override // w67
    public final boolean d(g67 g67Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof dn2) {
            ((dn2) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.r);
        toolbar.removeView(toolbar.n);
        toolbar.r = null;
        ArrayList arrayList = toolbar.V;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        g67Var.C = false;
        g67Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // w67
    public final boolean i(g67 g67Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = g67Var.getActionView();
        toolbar.r = actionView;
        this.b = g67Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            e3c h = Toolbar.h();
            h.a = (toolbar.E & ds7.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((e3c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        g67Var.C = true;
        g67Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof dn2) {
            ((dn2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // w67
    public final void j() {
        if (this.b != null) {
            c67 c67Var = this.a;
            if (c67Var != null) {
                int size = c67Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            d(this.b);
        }
    }

    @Override // w67
    public final void k(Context context, c67 c67Var) {
        g67 g67Var;
        c67 c67Var2 = this.a;
        if (c67Var2 != null && (g67Var = this.b) != null) {
            c67Var2.d(g67Var);
        }
        this.a = c67Var;
    }

    @Override // w67
    public final void f(c67 c67Var, boolean z) {
    }
}
