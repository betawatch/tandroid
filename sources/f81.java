// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f81 extends noc {
    public m8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ d25 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ mqa e;
    public final /* synthetic */ u81 f;

    public f81(u81 u81Var, Context context, d25 d25Var, e eVar, mqa mqaVar) {
        this.f = u81Var;
        this.b = context;
        this.c = d25Var;
        this.d = eVar;
        this.e = mqaVar;
    }

    @Override // noc
    public final void b(View view, int i, int i2) {
        u81 u81Var = this.f;
        lc9 a = u81Var.a(view);
        ArrayList arrayList = u81Var.f;
        a.setAdapter(((s81) arrayList.get(i)).c);
        if (((s81) arrayList.get(i)).b == 1 || ((s81) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new l95(3));
        } else {
            view.getContext();
            a.setLayoutManager(new u86());
        }
        a.setTag(Integer.valueOf(((s81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((s81) arrayList.get(i)).b));
        if (this.e != null) {
            ((pc9) u81Var.n).K(view);
        }
    }

    @Override // noc
    public final View d(int i) {
        Context context = this.b;
        lc9 lc9Var = new lc9(context, null);
        d25 d25Var = this.c;
        if (d25Var != null) {
            d25Var.b(lc9Var);
        }
        yd3 yd3Var = (yd3) lc9Var.getItemAnimator();
        yd3Var.C = false;
        yd3Var.m = false;
        lc9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && d25Var != null) {
            lc9Var.setSections(false);
        }
        lc9Var.setCaptureSectionsDecoratorAllowed(true);
        u81 u81Var = this.f;
        if (i == 1) {
            lc9Var.setPadding(ol.M(2.0f), 0, 0, u81Var.w);
        } else {
            lc9Var.setPadding(0, 0, 0, u81Var.w);
        }
        lc9Var.setOnItemClickListener(new e81(this, lc9Var));
        lc9Var.setOnItemLongClickListener(new pe((Object) this, (Object) lc9Var, (Object) this.d, (byte) 9));
        return this.e == null ? lc9Var : new t81(lc9Var, context);
    }

    @Override // noc
    public final int e() {
        return this.f.f.size();
    }

    @Override // noc
    public final int f(int i) {
        return ((s81) this.f.f.get(i)).b;
    }

    @Override // noc
    public final CharSequence g(int i) {
        return ((s81) this.f.f.get(i)).a;
    }

    @Override // noc
    public final int h(int i) {
        return ((s81) this.f.f.get(i)).b;
    }
}
