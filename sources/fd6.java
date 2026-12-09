// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fd6 implements s87, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public y77 c;
    public ExpandedMenuView d;
    public r87 e;
    public ed6 f;

    public fd6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // s87
    public final boolean b(nmb nmbVar) {
        boolean hasVisibleItems = nmbVar.hasVisibleItems();
        Context context = nmbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        z77 z77Var = new z77();
        z77Var.a = nmbVar;
        qd qdVar = new qd(context, (byte) 0);
        bd bdVar = (bd) qdVar.c;
        fd6 fd6Var = new fd6(bdVar.a);
        z77Var.c = fd6Var;
        fd6Var.e = z77Var;
        nmbVar.b(fd6Var, context);
        fd6 fd6Var2 = z77Var.c;
        ed6 ed6Var = fd6Var2.f;
        if (ed6Var == null) {
            ed6Var = new ed6(fd6Var2);
            fd6Var2.f = ed6Var;
        }
        bdVar.i = ed6Var;
        bdVar.j = z77Var;
        View view = nmbVar.o;
        if (view != null) {
            bdVar.e = view;
        } else {
            bdVar.c = nmbVar.n;
            bdVar.d = nmbVar.m;
        }
        bdVar.h = z77Var;
        ee a0 = qdVar.a0();
        z77Var.b = a0;
        a0.setOnDismissListener(z77Var);
        WindowManager.LayoutParams attributes = z77Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        z77Var.b.show();
        r87 r87Var = this.e;
        if (r87Var == null) {
            return true;
        }
        r87Var.I0(nmbVar);
        return true;
    }

    @Override // s87
    public final boolean c() {
        return false;
    }

    @Override // s87
    public final void e(y77 y77Var, boolean z) {
        r87 r87Var = this.e;
        if (r87Var != null) {
            r87Var.e(y77Var, z);
        }
    }

    @Override // s87
    public final boolean f(c87 c87Var) {
        return false;
    }

    @Override // s87
    public final void h(r87 r87Var) {
        throw null;
    }

    @Override // s87
    public final boolean i(c87 c87Var) {
        return false;
    }

    @Override // s87
    public final void j() {
        ed6 ed6Var = this.f;
        if (ed6Var != null) {
            ed6Var.notifyDataSetChanged();
        }
    }

    @Override // s87
    public final void k(Context context, y77 y77Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = y77Var;
        ed6 ed6Var = this.f;
        if (ed6Var != null) {
            ed6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
