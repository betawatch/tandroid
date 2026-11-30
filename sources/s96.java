// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class s96 implements f57, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public l47 c;
    public ExpandedMenuView d;
    public e57 e;
    public r96 f;

    public s96(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // f57
    public final boolean b(xhb xhbVar) {
        boolean hasVisibleItems = xhbVar.hasVisibleItems();
        Context context = xhbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        m47 m47Var = new m47();
        m47Var.a = xhbVar;
        ed edVar = new ed(context, (byte) 0);
        qc qcVar = (qc) edVar.c;
        s96 s96Var = new s96(qcVar.a);
        m47Var.c = s96Var;
        s96Var.e = m47Var;
        xhbVar.b(s96Var, context);
        s96 s96Var2 = m47Var.c;
        r96 r96Var = s96Var2.f;
        if (r96Var == null) {
            r96Var = new r96(s96Var2);
            s96Var2.f = r96Var;
        }
        qcVar.i = r96Var;
        qcVar.j = m47Var;
        View view = xhbVar.o;
        if (view != null) {
            qcVar.e = view;
        } else {
            qcVar.c = xhbVar.n;
            qcVar.d = xhbVar.m;
        }
        qcVar.h = m47Var;
        jd a0 = edVar.a0();
        m47Var.b = a0;
        a0.setOnDismissListener(m47Var);
        WindowManager.LayoutParams attributes = m47Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        m47Var.b.show();
        e57 e57Var = this.e;
        if (e57Var == null) {
            return true;
        }
        e57Var.x0(xhbVar);
        return true;
    }

    @Override // f57
    public final boolean c() {
        return false;
    }

    @Override // f57
    public final boolean e(p47 p47Var) {
        return false;
    }

    @Override // f57
    public final void f(l47 l47Var, boolean z) {
        e57 e57Var = this.e;
        if (e57Var != null) {
            e57Var.f(l47Var, z);
        }
    }

    @Override // f57
    public final void h(e57 e57Var) {
        throw null;
    }

    @Override // f57
    public final boolean i(p47 p47Var) {
        return false;
    }

    @Override // f57
    public final void j() {
        r96 r96Var = this.f;
        if (r96Var != null) {
            r96Var.notifyDataSetChanged();
        }
    }

    @Override // f57
    public final void k(Context context, l47 l47Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = l47Var;
        r96 r96Var = this.f;
        if (r96Var != null) {
            r96Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
