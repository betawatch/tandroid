// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class lb6 implements y67, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public e67 c;
    public ExpandedMenuView d;
    public x67 e;
    public kb6 f;

    public lb6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // y67
    public final boolean b(wjb wjbVar) {
        boolean hasVisibleItems = wjbVar.hasVisibleItems();
        Context context = wjbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        f67 f67Var = new f67();
        f67Var.a = wjbVar;
        md mdVar = new md(context, (byte) 0);
        yc ycVar = (yc) mdVar.c;
        lb6 lb6Var = new lb6(ycVar.a);
        f67Var.c = lb6Var;
        lb6Var.e = f67Var;
        wjbVar.b(lb6Var, context);
        lb6 lb6Var2 = f67Var.c;
        kb6 kb6Var = lb6Var2.f;
        if (kb6Var == null) {
            kb6Var = new kb6(lb6Var2);
            lb6Var2.f = kb6Var;
        }
        ycVar.i = kb6Var;
        ycVar.j = f67Var;
        View view = wjbVar.o;
        if (view != null) {
            ycVar.e = view;
        } else {
            ycVar.c = wjbVar.n;
            ycVar.d = wjbVar.m;
        }
        ycVar.h = f67Var;
        rd b0 = mdVar.b0();
        f67Var.b = b0;
        b0.setOnDismissListener(f67Var);
        WindowManager.LayoutParams attributes = f67Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        f67Var.b.show();
        x67 x67Var = this.e;
        if (x67Var == null) {
            return true;
        }
        x67Var.C(wjbVar);
        return true;
    }

    @Override // y67
    public final boolean c() {
        return false;
    }

    @Override // y67
    public final boolean d(i67 i67Var) {
        return false;
    }

    @Override // y67
    public final void f(e67 e67Var, boolean z) {
        x67 x67Var = this.e;
        if (x67Var != null) {
            x67Var.f(e67Var, z);
        }
    }

    @Override // y67
    public final void g(x67 x67Var) {
        throw null;
    }

    @Override // y67
    public final boolean i(i67 i67Var) {
        return false;
    }

    @Override // y67
    public final void j() {
        kb6 kb6Var = this.f;
        if (kb6Var != null) {
            kb6Var.notifyDataSetChanged();
        }
    }

    @Override // y67
    public final void k(Context context, e67 e67Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = e67Var;
        kb6 kb6Var = this.f;
        if (kb6Var != null) {
            kb6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
