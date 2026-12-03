// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jb6 implements w67, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public c67 c;
    public ExpandedMenuView d;
    public v67 e;
    public ib6 f;

    public jb6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // w67
    public final boolean b(vjb vjbVar) {
        boolean hasVisibleItems = vjbVar.hasVisibleItems();
        Context context = vjbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        d67 d67Var = new d67();
        d67Var.a = vjbVar;
        ld ldVar = new ld(context, (byte) 0);
        xc xcVar = (xc) ldVar.c;
        jb6 jb6Var = new jb6(xcVar.a);
        d67Var.c = jb6Var;
        jb6Var.e = d67Var;
        vjbVar.b(jb6Var, context);
        jb6 jb6Var2 = d67Var.c;
        ib6 ib6Var = jb6Var2.f;
        if (ib6Var == null) {
            ib6Var = new ib6(jb6Var2);
            jb6Var2.f = ib6Var;
        }
        xcVar.i = ib6Var;
        xcVar.j = d67Var;
        View view = vjbVar.o;
        if (view != null) {
            xcVar.e = view;
        } else {
            xcVar.c = vjbVar.n;
            xcVar.d = vjbVar.m;
        }
        xcVar.h = d67Var;
        qd b0 = ldVar.b0();
        d67Var.b = b0;
        b0.setOnDismissListener(d67Var);
        WindowManager.LayoutParams attributes = d67Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        d67Var.b.show();
        v67 v67Var = this.e;
        if (v67Var == null) {
            return true;
        }
        v67Var.C(vjbVar);
        return true;
    }

    @Override // w67
    public final boolean c() {
        return false;
    }

    @Override // w67
    public final boolean d(g67 g67Var) {
        return false;
    }

    @Override // w67
    public final void f(c67 c67Var, boolean z) {
        v67 v67Var = this.e;
        if (v67Var != null) {
            v67Var.f(c67Var, z);
        }
    }

    @Override // w67
    public final void g(v67 v67Var) {
        throw null;
    }

    @Override // w67
    public final boolean i(g67 g67Var) {
        return false;
    }

    @Override // w67
    public final void j() {
        ib6 ib6Var = this.f;
        if (ib6Var != null) {
            ib6Var.notifyDataSetChanged();
        }
    }

    @Override // w67
    public final void k(Context context, c67 c67Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = c67Var;
        ib6 ib6Var = this.f;
        if (ib6Var != null) {
            ib6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
