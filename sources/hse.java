// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hse implements d97 {
    public j87 a;
    public n87 b;
    public final /* synthetic */ Toolbar c;

    public hse(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // d97
    public final boolean b(fmb fmbVar) {
        return false;
    }

    @Override // d97
    public final boolean c() {
        return false;
    }

    @Override // d97
    public final boolean d(n87 n87Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof gn2) {
            ((gn2) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.r);
        toolbar.removeView(toolbar.n);
        toolbar.r = null;
        ArrayList arrayList = toolbar.b0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        n87Var.C = false;
        n87Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // d97
    public final boolean i(n87 n87Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = n87Var.getActionView();
        toolbar.r = actionView;
        this.b = n87Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            ise h = Toolbar.h();
            h.a = (toolbar.H & yv7.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((ise) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.b0.add(childAt);
            }
        }
        toolbar.requestLayout();
        n87Var.C = true;
        n87Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof gn2) {
            ((gn2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // d97
    public final void j() {
        if (this.b != null) {
            j87 j87Var = this.a;
            if (j87Var != null) {
                int size = j87Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            d(this.b);
        }
    }

    @Override // d97
    public final void k(Context context, j87 j87Var) {
        n87 n87Var;
        j87 j87Var2 = this.a;
        if (j87Var2 != null && (n87Var = this.b) != null) {
            j87Var2.d(n87Var);
        }
        this.a = j87Var;
    }

    @Override // d97
    public final void e(j87 j87Var, boolean z) {
    }
}
