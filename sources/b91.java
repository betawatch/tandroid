// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b91 extends ijf {
    public m8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ d65 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ fua e;
    public final /* synthetic */ q91 f;

    public b91(q91 q91Var, Context context, d65 d65Var, e eVar, fua fuaVar) {
        this.f = q91Var;
        this.b = context;
        this.c = d65Var;
        this.d = eVar;
        this.e = fuaVar;
    }

    @Override // ijf
    public final void b(View view, int i, int i2) {
        q91 q91Var = this.f;
        ch9 a = q91Var.a(view);
        ArrayList arrayList = q91Var.f;
        a.setAdapter(((o91) arrayList.get(i)).c);
        if (((o91) arrayList.get(i)).b == 1 || ((o91) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new pd5(3));
        } else {
            view.getContext();
            a.setLayoutManager(new xb6());
        }
        a.setTag(Integer.valueOf(((o91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((o91) arrayList.get(i)).b));
        if (this.e != null) {
            ((eh9) q91Var.n).L(view);
        }
    }

    @Override // ijf
    public final View d(int i) {
        Context context = this.b;
        ch9 ch9Var = new ch9(context, null);
        d65 d65Var = this.c;
        if (d65Var != null) {
            d65Var.b(ch9Var);
        }
        re3 re3Var = (re3) ch9Var.getItemAnimator();
        re3Var.C = false;
        re3Var.m = false;
        ch9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && d65Var != null) {
            ch9Var.setSections(false);
        }
        ch9Var.setCaptureSectionsDecoratorAllowed(true);
        q91 q91Var = this.f;
        if (i == 1) {
            ch9Var.setPadding(nm.M(2.0f), 0, 0, q91Var.w);
        } else {
            ch9Var.setPadding(0, 0, 0, q91Var.w);
        }
        ch9Var.setOnItemClickListener(new a91(this, ch9Var));
        ch9Var.setOnItemLongClickListener(new ag((Object) this, (Object) ch9Var, (Object) this.d, (byte) 9));
        return this.e == null ? ch9Var : new p91(ch9Var, context);
    }

    @Override // ijf
    public final int e() {
        return this.f.f.size();
    }

    @Override // ijf
    public final int f(int i) {
        return ((o91) this.f.f.get(i)).b;
    }

    @Override // ijf
    public final CharSequence g(int i) {
        return ((o91) this.f.f.get(i)).a;
    }

    @Override // ijf
    public final int h(int i) {
        return ((o91) this.f.f.get(i)).b;
    }
}
