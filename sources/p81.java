// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p81 extends mrf {
    public o8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ j35 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ ona e;
    public final /* synthetic */ e91 f;

    public p81(e91 e91Var, Context context, j35 j35Var, e eVar, ona onaVar) {
        this.f = e91Var;
        this.b = context;
        this.c = j35Var;
        this.d = eVar;
        this.e = onaVar;
    }

    @Override // mrf
    public final void b(View view, int i, int i2) {
        e91 e91Var = this.f;
        rb9 a = e91Var.a(view);
        ArrayList arrayList = e91Var.f;
        a.setAdapter(((c91) arrayList.get(i)).c);
        if (((c91) arrayList.get(i)).b == 1 || ((c91) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new va5(3));
        } else {
            view.getContext();
            a.setLayoutManager(new l86());
        }
        a.setTag(Integer.valueOf(((c91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((c91) arrayList.get(i)).b));
        if (this.e != null) {
            ((tb9) e91Var.n).K(view);
        }
    }

    @Override // mrf
    public final View d(int i) {
        Context context = this.b;
        rb9 rb9Var = new rb9(context, null);
        j35 j35Var = this.c;
        if (j35Var != null) {
            j35Var.b(rb9Var);
        }
        ad3 ad3Var = (ad3) rb9Var.getItemAnimator();
        ad3Var.C = false;
        ad3Var.m = false;
        rb9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && j35Var != null) {
            rb9Var.setSections(false);
        }
        rb9Var.setCaptureSectionsDecoratorAllowed(true);
        e91 e91Var = this.f;
        if (i == 1) {
            rb9Var.setPadding(pm.M(2.0f), 0, 0, e91Var.w);
        } else {
            rb9Var.setPadding(0, 0, 0, e91Var.w);
        }
        rb9Var.setOnItemClickListener(new o81(this, rb9Var));
        rb9Var.setOnItemLongClickListener(new cg((Object) this, (Object) rb9Var, (Object) this.d, (byte) 9));
        return this.e == null ? rb9Var : new d91(rb9Var, context);
    }

    @Override // mrf
    public final int e() {
        return this.f.f.size();
    }

    @Override // mrf
    public final int f(int i) {
        return ((c91) this.f.f.get(i)).b;
    }

    @Override // mrf
    public final CharSequence g(int i) {
        return ((c91) this.f.f.get(i)).a;
    }

    @Override // mrf
    public final int h(int i) {
        return ((c91) this.f.f.get(i)).b;
    }
}
