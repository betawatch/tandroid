// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class re6 implements ja7, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public p97 c;
    public ExpandedMenuView d;
    public ia7 e;
    public qe6 f;

    public re6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // ja7
    public final boolean b(nqb nqbVar) {
        boolean hasVisibleItems = nqbVar.hasVisibleItems();
        Context context = nqbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        q97 q97Var = new q97();
        q97Var.a = nqbVar;
        qd qdVar = new qd(context, (byte) 0);
        bd bdVar = (bd) qdVar.c;
        re6 re6Var = new re6(bdVar.a);
        q97Var.c = re6Var;
        re6Var.e = q97Var;
        nqbVar.b(re6Var, context);
        re6 re6Var2 = q97Var.c;
        qe6 qe6Var = re6Var2.f;
        if (qe6Var == null) {
            qe6Var = new qe6(re6Var2);
            re6Var2.f = qe6Var;
        }
        bdVar.i = qe6Var;
        bdVar.j = q97Var;
        View view = nqbVar.o;
        if (view != null) {
            bdVar.e = view;
        } else {
            bdVar.c = nqbVar.n;
            bdVar.d = nqbVar.m;
        }
        bdVar.h = q97Var;
        ee a0 = qdVar.a0();
        q97Var.b = a0;
        a0.setOnDismissListener(q97Var);
        WindowManager.LayoutParams attributes = q97Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        q97Var.b.show();
        ia7 ia7Var = this.e;
        if (ia7Var == null) {
            return true;
        }
        ia7Var.g0(nqbVar);
        return true;
    }

    @Override // ja7
    public final boolean c() {
        return false;
    }

    @Override // ja7
    public final boolean d(t97 t97Var) {
        return false;
    }

    @Override // ja7
    public final void g(p97 p97Var, boolean z) {
        ia7 ia7Var = this.e;
        if (ia7Var != null) {
            ia7Var.g(p97Var, z);
        }
    }

    @Override // ja7
    public final void h(ia7 ia7Var) {
        throw null;
    }

    @Override // ja7
    public final boolean i(t97 t97Var) {
        return false;
    }

    @Override // ja7
    public final void j() {
        qe6 qe6Var = this.f;
        if (qe6Var != null) {
            qe6Var.notifyDataSetChanged();
        }
    }

    @Override // ja7
    public final void k(Context context, p97 p97Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = p97Var;
        qe6 qe6Var = this.f;
        if (qe6Var != null) {
            qe6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
