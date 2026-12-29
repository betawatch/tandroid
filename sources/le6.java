// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class le6 implements ja7, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public p97 c;
    public ExpandedMenuView d;
    public ia7 e;
    public ke6 f;

    public le6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // ja7
    public final boolean b(nob nobVar) {
        boolean hasVisibleItems = nobVar.hasVisibleItems();
        Context context = nobVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        q97 q97Var = new q97();
        q97Var.a = nobVar;
        ne neVar = new ne(context);
        yd ydVar = (yd) neVar.c;
        le6 le6Var = new le6(ydVar.a);
        q97Var.c = le6Var;
        le6Var.e = q97Var;
        nobVar.b(le6Var, context);
        le6 le6Var2 = q97Var.c;
        ke6 ke6Var = le6Var2.f;
        if (ke6Var == null) {
            ke6Var = new ke6(le6Var2);
            le6Var2.f = ke6Var;
        }
        ydVar.i = ke6Var;
        ydVar.j = q97Var;
        View view = nobVar.o;
        if (view != null) {
            ydVar.e = view;
        } else {
            ydVar.c = nobVar.n;
            ydVar.d = nobVar.m;
        }
        ydVar.h = q97Var;
        af r = neVar.r();
        q97Var.b = r;
        r.setOnDismissListener(q97Var);
        WindowManager.LayoutParams attributes = q97Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        q97Var.b.show();
        ia7 ia7Var = this.e;
        if (ia7Var == null) {
            return true;
        }
        ia7Var.z0(nobVar);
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
    public final void e(p97 p97Var, boolean z) {
        ia7 ia7Var = this.e;
        if (ia7Var != null) {
            ia7Var.e(p97Var, z);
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
        ke6 ke6Var = this.f;
        if (ke6Var != null) {
            ke6Var.notifyDataSetChanged();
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
        ke6 ke6Var = this.f;
        if (ke6Var != null) {
            ke6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
