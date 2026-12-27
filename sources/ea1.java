// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ea1 extends ine {
    public o8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ da5 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ l2b e;
    public final /* synthetic */ ta1 f;

    public ea1(ta1 ta1Var, Context context, da5 da5Var, e eVar, l2b l2bVar) {
        this.f = ta1Var;
        this.b = context;
        this.c = da5Var;
        this.d = eVar;
        this.e = l2bVar;
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
        ta1 ta1Var = this.f;
        pn9 a = ta1Var.a(view);
        ArrayList arrayList = ta1Var.f;
        a.setAdapter(((ra1) arrayList.get(i)).c);
        if (((ra1) arrayList.get(i)).b == 1 || ((ra1) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new ph5(3));
        } else {
            view.getContext();
            a.setLayoutManager(new vh6());
        }
        a.setTag(Integer.valueOf(((ra1) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((ra1) arrayList.get(i)).b));
        if (this.e != null) {
            ((sn9) ta1Var.n).L(view);
        }
    }

    @Override // ine
    public final View d(int i) {
        Context context = this.b;
        pn9 pn9Var = new pn9(context, null);
        da5 da5Var = this.c;
        if (da5Var != null) {
            da5Var.b(pn9Var);
        }
        kh3 kh3Var = (kh3) pn9Var.getItemAnimator();
        kh3Var.C = false;
        kh3Var.m = false;
        pn9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && da5Var != null) {
            pn9Var.setSections(false);
        }
        pn9Var.setCaptureSectionsDecoratorAllowed(true);
        ta1 ta1Var = this.f;
        if (i == 1) {
            pn9Var.setPadding(an.M(2.0f), 0, 0, ta1Var.w);
        } else {
            pn9Var.setPadding(0, 0, 0, ta1Var.w);
        }
        pn9Var.setOnItemClickListener(new da1(this, pn9Var));
        pn9Var.setOnItemLongClickListener(new dg((Object) this, (Object) pn9Var, (Object) this.d, (byte) 9));
        return this.e == null ? pn9Var : new sa1(pn9Var, context);
    }

    @Override // ine
    public final int e() {
        return this.f.f.size();
    }

    @Override // ine
    public final int f(int i) {
        return ((ra1) this.f.f.get(i)).b;
    }

    @Override // ine
    public final CharSequence g(int i) {
        return ((ra1) this.f.f.get(i)).a;
    }

    @Override // ine
    public final int h(int i) {
        return ((ra1) this.f.f.get(i)).b;
    }
}
