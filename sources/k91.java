// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k91 extends h3d {
    public o8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ b95 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ e2b e;
    public final /* synthetic */ aa1 f;

    public k91(aa1 aa1Var, Context context, b95 b95Var, e eVar, e2b e2bVar) {
        this.f = aa1Var;
        this.b = context;
        this.c = b95Var;
        this.d = eVar;
        this.e = e2bVar;
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
        aa1 aa1Var = this.f;
        bn9 a = aa1Var.a(view);
        ArrayList arrayList = aa1Var.f;
        a.setAdapter(((y91) arrayList.get(i)).c);
        if (((y91) arrayList.get(i)).b == 1 || ((y91) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new tg5(3));
        } else {
            view.getContext();
            a.setLayoutManager(new ug6());
        }
        a.setTag(Integer.valueOf(((y91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((y91) arrayList.get(i)).b));
        if (this.e != null) {
            ((en9) aa1Var.n).L(view);
        }
    }

    @Override // h3d
    public final View d(int i) {
        Context context = this.b;
        bn9 bn9Var = new bn9(context, null);
        b95 b95Var = this.c;
        if (b95Var != null) {
            b95Var.b(bn9Var);
        }
        pg3 pg3Var = (pg3) bn9Var.getItemAnimator();
        pg3Var.C = false;
        pg3Var.m = false;
        bn9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && b95Var != null) {
            bn9Var.setSections(false);
        }
        bn9Var.setCaptureSectionsDecoratorAllowed(true);
        aa1 aa1Var = this.f;
        if (i == 1) {
            bn9Var.setPadding(cm.M(2.0f), 0, 0, aa1Var.w);
        } else {
            bn9Var.setPadding(0, 0, 0, aa1Var.w);
        }
        bn9Var.setOnItemClickListener(new j91(this, bn9Var));
        bn9Var.setOnItemLongClickListener(new df((Object) this, (Object) bn9Var, (Object) this.d, (byte) 9));
        return this.e == null ? bn9Var : new z91(bn9Var, context);
    }

    @Override // h3d
    public final int e() {
        return this.f.f.size();
    }

    @Override // h3d
    public final int f(int i) {
        return ((y91) this.f.f.get(i)).b;
    }

    @Override // h3d
    public final CharSequence g(int i) {
        return ((y91) this.f.f.get(i)).a;
    }

    @Override // h3d
    public final int h(int i) {
        return ((y91) this.f.f.get(i)).b;
    }
}
