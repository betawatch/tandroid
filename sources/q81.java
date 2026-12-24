// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class q81 extends gwc {
    public o8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ x45 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ bwa e;
    public final /* synthetic */ g91 f;

    public q81(g91 g91Var, Context context, x45 x45Var, e eVar, bwa bwaVar) {
        this.f = g91Var;
        this.b = context;
        this.c = x45Var;
        this.d = eVar;
        this.e = bwaVar;
    }

    @Override // gwc
    public final void b(View view, int i, int i2) {
        g91 g91Var = this.f;
        bi9 a = g91Var.a(view);
        ArrayList arrayList = g91Var.f;
        a.setAdapter(((e91) arrayList.get(i)).c);
        if (((e91) arrayList.get(i)).b == 1 || ((e91) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new jc5(3));
        } else {
            view.getContext();
            a.setLayoutManager(new cc6());
        }
        a.setTag(Integer.valueOf(((e91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((e91) arrayList.get(i)).b));
        if (this.e != null) {
            ((ei9) g91Var.n).L(view);
        }
    }

    @Override // gwc
    public final View d(int i) {
        Context context = this.b;
        bi9 bi9Var = new bi9(context, null);
        x45 x45Var = this.c;
        if (x45Var != null) {
            x45Var.b(bi9Var);
        }
        qe3 qe3Var = (qe3) bi9Var.getItemAnimator();
        qe3Var.C = false;
        qe3Var.m = false;
        bi9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && x45Var != null) {
            bi9Var.setSections(false);
        }
        bi9Var.setCaptureSectionsDecoratorAllowed(true);
        g91 g91Var = this.f;
        if (i == 1) {
            bi9Var.setPadding(bm.M(2.0f), 0, 0, g91Var.w);
        } else {
            bi9Var.setPadding(0, 0, 0, g91Var.w);
        }
        bi9Var.setOnItemClickListener(new p81(this, bi9Var));
        bi9Var.setOnItemLongClickListener(new cf((Object) this, (Object) bi9Var, (Object) this.d, (byte) 9));
        return this.e == null ? bi9Var : new f91(bi9Var, context);
    }

    @Override // gwc
    public final int e() {
        return this.f.f.size();
    }

    @Override // gwc
    public final int f(int i) {
        return ((e91) this.f.f.get(i)).b;
    }

    @Override // gwc
    public final CharSequence g(int i) {
        return ((e91) this.f.f.get(i)).a;
    }

    @Override // gwc
    public final int h(int i) {
        return ((e91) this.f.f.get(i)).b;
    }
}
