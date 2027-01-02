// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u86 implements z37, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public f37 c;
    public ExpandedMenuView d;
    public y37 e;
    public t86 f;

    public u86(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // z37
    public final void b(f37 f37Var, boolean z) {
        y37 y37Var = this.e;
        if (y37Var != null) {
            y37Var.b(f37Var, z);
        }
    }

    @Override // z37
    public final boolean c(ubb ubbVar) {
        boolean hasVisibleItems = ubbVar.hasVisibleItems();
        Context context = ubbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        g37 g37Var = new g37();
        g37Var.a = ubbVar;
        pe peVar = new pe(context);
        ae aeVar = (ae) peVar.c;
        u86 u86Var = new u86((ContextThemeWrapper) aeVar.c);
        g37Var.c = u86Var;
        u86Var.e = g37Var;
        ubbVar.b(u86Var, context);
        u86 u86Var2 = g37Var.c;
        t86 t86Var = u86Var2.f;
        if (t86Var == null) {
            t86Var = new t86(u86Var2);
            u86Var2.f = t86Var;
        }
        aeVar.l = t86Var;
        aeVar.m = g37Var;
        View view = ubbVar.o;
        if (view != null) {
            aeVar.h = view;
        } else {
            aeVar.e = ubbVar.n;
            aeVar.f = ubbVar.m;
        }
        aeVar.k = g37Var;
        cf E = peVar.E();
        g37Var.b = E;
        E.setOnDismissListener(g37Var);
        WindowManager.LayoutParams attributes = g37Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        g37Var.b.show();
        y37 y37Var = this.e;
        if (y37Var == null) {
            return true;
        }
        y37Var.o1(ubbVar);
        return true;
    }

    @Override // z37
    public final boolean d() {
        return false;
    }

    @Override // z37
    public final boolean f(j37 j37Var) {
        return false;
    }

    @Override // z37
    public final void g(y37 y37Var) {
        throw null;
    }

    @Override // z37
    public final boolean h(j37 j37Var) {
        return false;
    }

    @Override // z37
    public final void i() {
        t86 t86Var = this.f;
        if (t86Var != null) {
            t86Var.notifyDataSetChanged();
        }
    }

    @Override // z37
    public final void k(Context context, f37 f37Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = f37Var;
        t86 t86Var = this.f;
        if (t86Var != null) {
            t86Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
