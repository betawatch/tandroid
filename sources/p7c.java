// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class p7c implements f97 {
    public l87 a;
    public p87 b;
    public final /* synthetic */ Toolbar c;

    public p7c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // f97
    public final boolean b(eob eobVar) {
        return false;
    }

    @Override // f97
    public final boolean c() {
        return false;
    }

    @Override // f97
    public final boolean g(p87 p87Var) {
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
        p87Var.C = false;
        p87Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // f97
    public final boolean i(p87 p87Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = p87Var.getActionView();
        toolbar.r = actionView;
        this.b = p87Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            q7c h = Toolbar.h();
            h.a = (toolbar.E & sv7.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((q7c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        p87Var.C = true;
        p87Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof yn2) {
            ((yn2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // f97
    public final void j() {
        if (this.b != null) {
            l87 l87Var = this.a;
            if (l87Var != null) {
                int size = l87Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            g(this.b);
        }
    }

    @Override // f97
    public final void k(Context context, l87 l87Var) {
        p87 p87Var;
        l87 l87Var2 = this.a;
        if (l87Var2 != null && (p87Var = this.b) != null) {
            l87Var2.d(p87Var);
        }
        this.a = l87Var;
    }

    @Override // f97
    public final void e(l87 l87Var, boolean z) {
    }
}
