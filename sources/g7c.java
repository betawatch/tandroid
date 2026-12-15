// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class g7c implements b97 {
    public h87 a;
    public l87 b;
    public final /* synthetic */ Toolbar c;

    public g7c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // b97
    public final boolean b(unb unbVar) {
        return false;
    }

    @Override // b97
    public final boolean c() {
        return false;
    }

    @Override // b97
    public final boolean g(l87 l87Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof yn2) {
            ((yn2) callback).onActionViewCollapsed();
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
        l87Var.C = false;
        l87Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // b97
    public final boolean i(l87 l87Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = l87Var.getActionView();
        toolbar.r = actionView;
        this.b = l87Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            h7c h = Toolbar.h();
            h.a = (toolbar.E & ov7.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((h7c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        l87Var.C = true;
        l87Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof yn2) {
            ((yn2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // b97
    public final void j() {
        if (this.b != null) {
            h87 h87Var = this.a;
            if (h87Var != null) {
                int size = h87Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            g(this.b);
        }
    }

    @Override // b97
    public final void k(Context context, h87 h87Var) {
        l87 l87Var;
        h87 h87Var2 = this.a;
        if (h87Var2 != null && (l87Var = this.b) != null) {
            h87Var2.d(l87Var);
        }
        this.a = h87Var;
    }

    @Override // b97
    public final void e(h87 h87Var, boolean z) {
    }
}
