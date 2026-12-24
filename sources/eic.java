// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eic implements kg7 {
    public qf7 a;
    public uf7 b;
    public final /* synthetic */ Toolbar c;

    public eic(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // kg7
    public final boolean b(hyb hybVar) {
        return false;
    }

    @Override // kg7
    public final boolean c() {
        return false;
    }

    @Override // kg7
    public final boolean e(uf7 uf7Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof dq2) {
            ((dq2) callback).onActionViewCollapsed();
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
        uf7Var.C = false;
        uf7Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // kg7
    public final boolean i(uf7 uf7Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = uf7Var.getActionView();
        toolbar.r = actionView;
        this.b = uf7Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            fic h = Toolbar.h();
            h.a = (toolbar.H & j38.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((fic) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.b0.add(childAt);
            }
        }
        toolbar.requestLayout();
        uf7Var.C = true;
        uf7Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof dq2) {
            ((dq2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // kg7
    public final void j() {
        if (this.b != null) {
            qf7 qf7Var = this.a;
            if (qf7Var != null) {
                int size = qf7Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            e(this.b);
        }
    }

    @Override // kg7
    public final void k(Context context, qf7 qf7Var) {
        uf7 uf7Var;
        qf7 qf7Var2 = this.a;
        if (qf7Var2 != null && (uf7Var = this.b) != null) {
            qf7Var2.d(uf7Var);
        }
        this.a = qf7Var;
    }

    @Override // kg7
    public final void f(qf7 qf7Var, boolean z) {
    }
}
