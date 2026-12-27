// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kk6 implements nf7, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public te7 c;
    public ExpandedMenuView d;
    public mf7 e;
    public jk6 f;

    public kk6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // nf7
    public final boolean b(vwb vwbVar) {
        boolean hasVisibleItems = vwbVar.hasVisibleItems();
        Context context = vwbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ue7 ue7Var = new ue7();
        ue7Var.a = vwbVar;
        re reVar = new re(context);
        ce ceVar = (ce) reVar.c;
        kk6 kk6Var = new kk6(ceVar.a);
        ue7Var.c = kk6Var;
        kk6Var.e = ue7Var;
        vwbVar.b(kk6Var, context);
        kk6 kk6Var2 = ue7Var.c;
        jk6 jk6Var = kk6Var2.f;
        if (jk6Var == null) {
            jk6Var = new jk6(kk6Var2);
            kk6Var2.f = jk6Var;
        }
        ceVar.i = jk6Var;
        ceVar.j = ue7Var;
        View view = vwbVar.o;
        if (view != null) {
            ceVar.e = view;
        } else {
            ceVar.c = vwbVar.n;
            ceVar.d = vwbVar.m;
        }
        ceVar.h = ue7Var;
        ef f0 = reVar.f0();
        ue7Var.b = f0;
        f0.setOnDismissListener(ue7Var);
        WindowManager.LayoutParams attributes = ue7Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        ue7Var.b.show();
        mf7 mf7Var = this.e;
        if (mf7Var == null) {
            return true;
        }
        mf7Var.E0(vwbVar);
        return true;
    }

    @Override // nf7
    public final boolean c() {
        return false;
    }

    @Override // nf7
    public final void e(te7 te7Var, boolean z) {
        mf7 mf7Var = this.e;
        if (mf7Var != null) {
            mf7Var.e(te7Var, z);
        }
    }

    @Override // nf7
    public final boolean g(xe7 xe7Var) {
        return false;
    }

    @Override // nf7
    public final void h(mf7 mf7Var) {
        throw null;
    }

    @Override // nf7
    public final boolean i(xe7 xe7Var) {
        return false;
    }

    @Override // nf7
    public final void j() {
        jk6 jk6Var = this.f;
        if (jk6Var != null) {
            jk6Var.notifyDataSetChanged();
        }
    }

    @Override // nf7
    public final void k(Context context, te7 te7Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = te7Var;
        jk6 jk6Var = this.f;
        if (jk6Var != null) {
            jk6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
