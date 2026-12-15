// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class t81 extends xsc {
    public o8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ m45 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ iua e;
    public final /* synthetic */ j91 f;

    public t81(j91 j91Var, Context context, m45 m45Var, e eVar, iua iuaVar) {
        this.f = j91Var;
        this.b = context;
        this.c = m45Var;
        this.d = eVar;
        this.e = iuaVar;
    }

    @Override // xsc
    public final void b(View view, int i, int i2) {
        j91 j91Var = this.f;
        eg9 a = j91Var.a(view);
        ArrayList arrayList = j91Var.f;
        a.setAdapter(((h91) arrayList.get(i)).c);
        if (((h91) arrayList.get(i)).b == 1 || ((h91) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new bc5(3));
        } else {
            view.getContext();
            a.setLayoutManager(new ob6());
        }
        a.setTag(Integer.valueOf(((h91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((h91) arrayList.get(i)).b));
        if (this.e != null) {
            ((hg9) j91Var.n).L(view);
        }
    }

    @Override // xsc
    public final View d(int i) {
        Context context = this.b;
        eg9 eg9Var = new eg9(context, null);
        m45 m45Var = this.c;
        if (m45Var != null) {
            m45Var.b(eg9Var);
        }
        ve3 ve3Var = (ve3) eg9Var.getItemAnimator();
        ve3Var.C = false;
        ve3Var.m = false;
        eg9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && m45Var != null) {
            eg9Var.setSections(false);
        }
        eg9Var.setCaptureSectionsDecoratorAllowed(true);
        j91 j91Var = this.f;
        if (i == 1) {
            eg9Var.setPadding(bm.M(2.0f), 0, 0, j91Var.w);
        } else {
            eg9Var.setPadding(0, 0, 0, j91Var.w);
        }
        eg9Var.setOnItemClickListener(new s81(this, eg9Var));
        eg9Var.setOnItemLongClickListener(new cf((Object) this, (Object) eg9Var, (Object) this.d, (byte) 9));
        return this.e == null ? eg9Var : new i91(eg9Var, context);
    }

    @Override // xsc
    public final int e() {
        return this.f.f.size();
    }

    @Override // xsc
    public final int f(int i) {
        return ((h91) this.f.f.get(i)).b;
    }

    @Override // xsc
    public final CharSequence g(int i) {
        return ((h91) this.f.f.get(i)).a;
    }

    @Override // xsc
    public final int h(int i) {
        return ((h91) this.f.f.get(i)).b;
    }
}
