// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qa6 implements d67, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public j57 c;
    public ExpandedMenuView d;
    public c67 e;
    public pa6 f;

    public qa6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // d67
    public final boolean b(djb djbVar) {
        boolean hasVisibleItems = djbVar.hasVisibleItems();
        Context context = djbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        k57 k57Var = new k57();
        k57Var.a = djbVar;
        dd ddVar = new dd(context, (byte) 0);
        pc pcVar = (pc) ddVar.c;
        qa6 qa6Var = new qa6(pcVar.a);
        k57Var.c = qa6Var;
        qa6Var.e = k57Var;
        djbVar.b(qa6Var, context);
        qa6 qa6Var2 = k57Var.c;
        pa6 pa6Var = qa6Var2.f;
        if (pa6Var == null) {
            pa6Var = new pa6(qa6Var2);
            qa6Var2.f = pa6Var;
        }
        pcVar.i = pa6Var;
        pcVar.j = k57Var;
        View view = djbVar.o;
        if (view != null) {
            pcVar.e = view;
        } else {
            pcVar.c = djbVar.n;
            pcVar.d = djbVar.m;
        }
        pcVar.h = k57Var;
        id b0 = ddVar.b0();
        k57Var.b = b0;
        b0.setOnDismissListener(k57Var);
        WindowManager.LayoutParams attributes = k57Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        k57Var.b.show();
        c67 c67Var = this.e;
        if (c67Var == null) {
            return true;
        }
        c67Var.L(djbVar);
        return true;
    }

    @Override // d67
    public final boolean c() {
        return false;
    }

    @Override // d67
    public final boolean d(n57 n57Var) {
        return false;
    }

    @Override // d67
    public final void f(j57 j57Var, boolean z) {
        c67 c67Var = this.e;
        if (c67Var != null) {
            c67Var.f(j57Var, z);
        }
    }

    @Override // d67
    public final void g(c67 c67Var) {
        throw null;
    }

    @Override // d67
    public final boolean i(n57 n57Var) {
        return false;
    }

    @Override // d67
    public final void j() {
        pa6 pa6Var = this.f;
        if (pa6Var != null) {
            pa6Var.notifyDataSetChanged();
        }
    }

    @Override // d67
    public final void k(Context context, j57 j57Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = j57Var;
        pa6 pa6Var = this.f;
        if (pa6Var != null) {
            pa6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
