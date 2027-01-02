// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i4f implements z37 {
    public f37 a;
    public j37 b;
    public final /* synthetic */ Toolbar c;

    public i4f(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // z37
    public final boolean c(ubb ubbVar) {
        return false;
    }

    @Override // z37
    public final boolean d() {
        return false;
    }

    @Override // z37
    public final boolean f(j37 j37Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof xk2) {
            ((xk2) callback).onActionViewCollapsed();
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
        j37Var.C = false;
        j37Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // z37
    public final boolean h(j37 j37Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = j37Var.getActionView();
        toolbar.r = actionView;
        this.b = j37Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            j4f h = Toolbar.h();
            h.a = (toolbar.H & jq7.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((j4f) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.b0.add(childAt);
            }
        }
        toolbar.requestLayout();
        j37Var.C = true;
        j37Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof xk2) {
            ((xk2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // z37
    public final void i() {
        if (this.b != null) {
            f37 f37Var = this.a;
            if (f37Var != null) {
                int size = f37Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            f(this.b);
        }
    }

    @Override // z37
    public final void k(Context context, f37 f37Var) {
        j37 j37Var;
        f37 f37Var2 = this.a;
        if (f37Var2 != null && (j37Var = this.b) != null) {
            f37Var2.d(j37Var);
        }
        this.a = f37Var;
    }

    @Override // z37
    public final void b(f37 f37Var, boolean z) {
    }
}
