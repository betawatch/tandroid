// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t81 extends zsc {
    public o8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ o45 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ kua e;
    public final /* synthetic */ j91 f;

    public t81(j91 j91Var, Context context, o45 o45Var, e eVar, kua kuaVar) {
        this.f = j91Var;
        this.b = context;
        this.c = o45Var;
        this.d = eVar;
        this.e = kuaVar;
    }

    @Override // zsc
    public final void b(View view, int i, int i2) {
        j91 j91Var = this.f;
        gg9 a = j91Var.a(view);
        ArrayList arrayList = j91Var.f;
        a.setAdapter(((h91) arrayList.get(i)).c);
        if (((h91) arrayList.get(i)).b == 1 || ((h91) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new dc5(3));
        } else {
            view.getContext();
            a.setLayoutManager(new qb6());
        }
        a.setTag(Integer.valueOf(((h91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((h91) arrayList.get(i)).b));
        if (this.e != null) {
            ((jg9) j91Var.n).L(view);
        }
    }

    @Override // zsc
    public final View d(int i) {
        Context context = this.b;
        gg9 gg9Var = new gg9(context, null);
        o45 o45Var = this.c;
        if (o45Var != null) {
            o45Var.b(gg9Var);
        }
        ve3 ve3Var = (ve3) gg9Var.getItemAnimator();
        ve3Var.C = false;
        ve3Var.m = false;
        gg9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && o45Var != null) {
            gg9Var.setSections(false);
        }
        gg9Var.setCaptureSectionsDecoratorAllowed(true);
        j91 j91Var = this.f;
        if (i == 1) {
            gg9Var.setPadding(bm.M(2.0f), 0, 0, j91Var.w);
        } else {
            gg9Var.setPadding(0, 0, 0, j91Var.w);
        }
        gg9Var.setOnItemClickListener(new s81(this, gg9Var));
        gg9Var.setOnItemLongClickListener(new cf((Object) this, (Object) gg9Var, (Object) this.d, (byte) 9));
        return this.e == null ? gg9Var : new i91(gg9Var, context);
    }

    @Override // zsc
    public final int e() {
        return this.f.f.size();
    }

    @Override // zsc
    public final int f(int i) {
        return ((h91) this.f.f.get(i)).b;
    }

    @Override // zsc
    public final CharSequence g(int i) {
        return ((h91) this.f.f.get(i)).a;
    }

    @Override // zsc
    public final int h(int i) {
        return ((h91) this.f.f.get(i)).b;
    }
}
