// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e4f implements j67 {
    public p57 a;
    public t57 b;
    public final /* synthetic */ Toolbar c;

    public e4f(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // j67
    public final boolean b(chb chbVar) {
        return false;
    }

    @Override // j67
    public final boolean c() {
        return false;
    }

    @Override // j67
    public final boolean g(t57 t57Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof tl2) {
            ((tl2) callback).onActionViewCollapsed();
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
        t57Var.C = false;
        t57Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // j67
    public final boolean i(t57 t57Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = t57Var.getActionView();
        toolbar.r = actionView;
        this.b = t57Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            f4f h = Toolbar.h();
            h.a = (toolbar.H & ws7.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((f4f) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.b0.add(childAt);
            }
        }
        toolbar.requestLayout();
        t57Var.C = true;
        t57Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof tl2) {
            ((tl2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // j67
    public final void j() {
        if (this.b != null) {
            p57 p57Var = this.a;
            if (p57Var != null) {
                int size = p57Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            g(this.b);
        }
    }

    @Override // j67
    public final void k(Context context, p57 p57Var) {
        t57 t57Var;
        p57 p57Var2 = this.a;
        if (p57Var2 != null && (t57Var = this.b) != null) {
            p57Var2.d(t57Var);
        }
        this.a = p57Var;
    }

    @Override // j67
    public final void d(p57 p57Var, boolean z) {
    }
}
