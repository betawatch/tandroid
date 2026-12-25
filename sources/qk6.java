// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qk6 implements vf7, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public bf7 c;
    public ExpandedMenuView d;
    public uf7 e;
    public pk6 f;

    public qk6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // vf7
    public final boolean b(cxb cxbVar) {
        boolean hasVisibleItems = cxbVar.hasVisibleItems();
        Context context = cxbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        cf7 cf7Var = new cf7();
        cf7Var.a = cxbVar;
        re reVar = new re(context);
        ce ceVar = (ce) reVar.c;
        qk6 qk6Var = new qk6(ceVar.a);
        cf7Var.c = qk6Var;
        qk6Var.e = cf7Var;
        cxbVar.b(qk6Var, context);
        qk6 qk6Var2 = cf7Var.c;
        pk6 pk6Var = qk6Var2.f;
        if (pk6Var == null) {
            pk6Var = new pk6(qk6Var2);
            qk6Var2.f = pk6Var;
        }
        ceVar.i = pk6Var;
        ceVar.j = cf7Var;
        View view = cxbVar.o;
        if (view != null) {
            ceVar.e = view;
        } else {
            ceVar.c = cxbVar.n;
            ceVar.d = cxbVar.m;
        }
        ceVar.h = cf7Var;
        ff g0 = reVar.g0();
        cf7Var.b = g0;
        g0.setOnDismissListener(cf7Var);
        WindowManager.LayoutParams attributes = cf7Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        cf7Var.b.show();
        uf7 uf7Var = this.e;
        if (uf7Var == null) {
            return true;
        }
        uf7Var.P(cxbVar);
        return true;
    }

    @Override // vf7
    public final boolean c() {
        return false;
    }

    @Override // vf7
    public final boolean e(ff7 ff7Var) {
        return false;
    }

    @Override // vf7
    public final void f(bf7 bf7Var, boolean z) {
        uf7 uf7Var = this.e;
        if (uf7Var != null) {
            uf7Var.f(bf7Var, z);
        }
    }

    @Override // vf7
    public final void h(uf7 uf7Var) {
        throw null;
    }

    @Override // vf7
    public final boolean i(ff7 ff7Var) {
        return false;
    }

    @Override // vf7
    public final void j() {
        pk6 pk6Var = this.f;
        if (pk6Var != null) {
            pk6Var.notifyDataSetChanged();
        }
    }

    @Override // vf7
    public final void k(Context context, bf7 bf7Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = bf7Var;
        pk6 pk6Var = this.f;
        if (pk6Var != null) {
            pk6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
