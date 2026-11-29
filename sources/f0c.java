// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f0c implements x47 {
    public d47 a;
    public h47 b;
    public final /* synthetic */ Toolbar c;

    public f0c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // x47
    public final boolean b(ahb ahbVar) {
        return false;
    }

    @Override // x47
    public final boolean c() {
        return false;
    }

    @Override // x47
    public final boolean e(h47 h47Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof tm2) {
            ((tm2) callback).onActionViewCollapsed();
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
        h47Var.C = false;
        h47Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // x47
    public final boolean i(h47 h47Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = h47Var.getActionView();
        toolbar.r = actionView;
        this.b = h47Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            g0c h = Toolbar.h();
            h.a = (toolbar.E & op7.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((g0c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        h47Var.C = true;
        h47Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof tm2) {
            ((tm2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // x47
    public final void j() {
        if (this.b != null) {
            d47 d47Var = this.a;
            if (d47Var != null) {
                int size = d47Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            e(this.b);
        }
    }

    @Override // x47
    public final void k(Context context, d47 d47Var) {
        h47 h47Var;
        d47 d47Var2 = this.a;
        if (d47Var2 != null && (h47Var = this.b) != null) {
            d47Var2.d(h47Var);
        }
        this.a = d47Var;
    }

    @Override // x47
    public final void f(d47 d47Var, boolean z) {
    }
}
