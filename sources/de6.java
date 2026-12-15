// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class de6 implements f97, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public l87 c;
    public ExpandedMenuView d;
    public e97 e;
    public ce6 f;

    public de6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // f97
    public final boolean b(eob eobVar) {
        boolean hasVisibleItems = eobVar.hasVisibleItems();
        Context context = eobVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        m87 m87Var = new m87();
        m87Var.a = eobVar;
        qd qdVar = new qd(context, (byte) 0);
        bd bdVar = (bd) qdVar.c;
        de6 de6Var = new de6(bdVar.a);
        m87Var.c = de6Var;
        de6Var.e = m87Var;
        eobVar.b(de6Var, context);
        de6 de6Var2 = m87Var.c;
        ce6 ce6Var = de6Var2.f;
        if (ce6Var == null) {
            ce6Var = new ce6(de6Var2);
            de6Var2.f = ce6Var;
        }
        bdVar.i = ce6Var;
        bdVar.j = m87Var;
        View view = eobVar.o;
        if (view != null) {
            bdVar.e = view;
        } else {
            bdVar.c = eobVar.n;
            bdVar.d = eobVar.m;
        }
        bdVar.h = m87Var;
        ee Z = qdVar.Z();
        m87Var.b = Z;
        Z.setOnDismissListener(m87Var);
        WindowManager.LayoutParams attributes = m87Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        m87Var.b.show();
        e97 e97Var = this.e;
        if (e97Var == null) {
            return true;
        }
        e97Var.I(eobVar);
        return true;
    }

    @Override // f97
    public final boolean c() {
        return false;
    }

    @Override // f97
    public final void e(l87 l87Var, boolean z) {
        e97 e97Var = this.e;
        if (e97Var != null) {
            e97Var.e(l87Var, z);
        }
    }

    @Override // f97
    public final boolean g(p87 p87Var) {
        return false;
    }

    @Override // f97
    public final void h(e97 e97Var) {
        throw null;
    }

    @Override // f97
    public final boolean i(p87 p87Var) {
        return false;
    }

    @Override // f97
    public final void j() {
        ce6 ce6Var = this.f;
        if (ce6Var != null) {
            ce6Var.notifyDataSetChanged();
        }
    }

    @Override // f97
    public final void k(Context context, l87 l87Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = l87Var;
        ce6 ce6Var = this.f;
        if (ce6Var != null) {
            ce6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
