// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class he6 implements d97, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public j87 c;
    public ExpandedMenuView d;
    public c97 e;
    public ge6 f;

    public he6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // d97
    public final boolean b(fmb fmbVar) {
        boolean hasVisibleItems = fmbVar.hasVisibleItems();
        Context context = fmbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        k87 k87Var = new k87();
        k87Var.a = fmbVar;
        ne neVar = new ne(context);
        yd ydVar = (yd) neVar.c;
        he6 he6Var = new he6(ydVar.a);
        k87Var.c = he6Var;
        he6Var.e = k87Var;
        fmbVar.b(he6Var, context);
        he6 he6Var2 = k87Var.c;
        ge6 ge6Var = he6Var2.f;
        if (ge6Var == null) {
            ge6Var = new ge6(he6Var2);
            he6Var2.f = ge6Var;
        }
        ydVar.i = ge6Var;
        ydVar.j = k87Var;
        View view = fmbVar.o;
        if (view != null) {
            ydVar.e = view;
        } else {
            ydVar.c = fmbVar.n;
            ydVar.d = fmbVar.m;
        }
        ydVar.h = k87Var;
        af r = neVar.r();
        k87Var.b = r;
        r.setOnDismissListener(k87Var);
        WindowManager.LayoutParams attributes = k87Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        k87Var.b.show();
        c97 c97Var = this.e;
        if (c97Var == null) {
            return true;
        }
        c97Var.A0(fmbVar);
        return true;
    }

    @Override // d97
    public final boolean c() {
        return false;
    }

    @Override // d97
    public final boolean d(n87 n87Var) {
        return false;
    }

    @Override // d97
    public final void e(j87 j87Var, boolean z) {
        c97 c97Var = this.e;
        if (c97Var != null) {
            c97Var.e(j87Var, z);
        }
    }

    @Override // d97
    public final void h(c97 c97Var) {
        throw null;
    }

    @Override // d97
    public final boolean i(n87 n87Var) {
        return false;
    }

    @Override // d97
    public final void j() {
        ge6 ge6Var = this.f;
        if (ge6Var != null) {
            ge6Var.notifyDataSetChanged();
        }
    }

    @Override // d97
    public final void k(Context context, j87 j87Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = j87Var;
        ge6 ge6Var = this.f;
        if (ge6Var != null) {
            ge6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
