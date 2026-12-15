// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fe6 implements h97, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public n87 c;
    public ExpandedMenuView d;
    public g97 e;
    public ee6 f;

    public fe6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // h97
    public final boolean b(gob gobVar) {
        boolean hasVisibleItems = gobVar.hasVisibleItems();
        Context context = gobVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        o87 o87Var = new o87();
        o87Var.a = gobVar;
        qd qdVar = new qd(context, (byte) 0);
        bd bdVar = (bd) qdVar.c;
        fe6 fe6Var = new fe6(bdVar.a);
        o87Var.c = fe6Var;
        fe6Var.e = o87Var;
        gobVar.b(fe6Var, context);
        fe6 fe6Var2 = o87Var.c;
        ee6 ee6Var = fe6Var2.f;
        if (ee6Var == null) {
            ee6Var = new ee6(fe6Var2);
            fe6Var2.f = ee6Var;
        }
        bdVar.i = ee6Var;
        bdVar.j = o87Var;
        View view = gobVar.o;
        if (view != null) {
            bdVar.e = view;
        } else {
            bdVar.c = gobVar.n;
            bdVar.d = gobVar.m;
        }
        bdVar.h = o87Var;
        ee Z = qdVar.Z();
        o87Var.b = Z;
        Z.setOnDismissListener(o87Var);
        WindowManager.LayoutParams attributes = o87Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        o87Var.b.show();
        g97 g97Var = this.e;
        if (g97Var == null) {
            return true;
        }
        g97Var.I(gobVar);
        return true;
    }

    @Override // h97
    public final boolean c() {
        return false;
    }

    @Override // h97
    public final void e(n87 n87Var, boolean z) {
        g97 g97Var = this.e;
        if (g97Var != null) {
            g97Var.e(n87Var, z);
        }
    }

    @Override // h97
    public final boolean g(r87 r87Var) {
        return false;
    }

    @Override // h97
    public final void h(g97 g97Var) {
        throw null;
    }

    @Override // h97
    public final boolean i(r87 r87Var) {
        return false;
    }

    @Override // h97
    public final void j() {
        ee6 ee6Var = this.f;
        if (ee6Var != null) {
            ee6Var.notifyDataSetChanged();
        }
    }

    @Override // h97
    public final void k(Context context, n87 n87Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = n87Var;
        ee6 ee6Var = this.f;
        if (ee6Var != null) {
            ee6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
