// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h81 extends plc {
    public m8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ o05 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ rna e;
    public final /* synthetic */ x81 f;

    public h81(x81 x81Var, Context context, o05 o05Var, e eVar, rna rnaVar) {
        this.f = x81Var;
        this.b = context;
        this.c = o05Var;
        this.d = eVar;
        this.e = rnaVar;
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
        x81 x81Var = this.f;
        u99 a = x81Var.a(view);
        ArrayList arrayList = x81Var.f;
        a.setAdapter(((v81) arrayList.get(i)).c);
        if (((v81) arrayList.get(i)).b == 1 || ((v81) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new m75(3));
        } else {
            view.getContext();
            a.setLayoutManager(new v66());
        }
        a.setTag(Integer.valueOf(((v81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((v81) arrayList.get(i)).b));
        if (this.e != null) {
            ((y99) x81Var.n).M(view);
        }
    }

    @Override // plc
    public final View d(int i) {
        Context context = this.b;
        u99 u99Var = new u99(context, null);
        o05 o05Var = this.c;
        if (o05Var != null) {
            o05Var.b(u99Var);
        }
        hd3 hd3Var = (hd3) u99Var.getItemAnimator();
        hd3Var.C = false;
        hd3Var.m = false;
        u99Var.setClipToPadding(false);
        if (i != 1 && i != 4 && o05Var != null) {
            u99Var.setSections(false);
        }
        u99Var.setCaptureSectionsDecoratorAllowed(true);
        x81 x81Var = this.f;
        if (i == 1) {
            u99Var.setPadding(hm.L(2.0f), 0, 0, x81Var.w);
        } else {
            u99Var.setPadding(0, 0, 0, x81Var.w);
        }
        u99Var.setOnItemClickListener(new g81(this, u99Var));
        u99Var.setOnItemLongClickListener(new jf((Object) this, (Object) u99Var, (Object) this.d, (byte) 9));
        return this.e == null ? u99Var : new w81(u99Var, context);
    }

    @Override // plc
    public final int e() {
        return this.f.f.size();
    }

    @Override // plc
    public final int f(int i) {
        return ((v81) this.f.f.get(i)).b;
    }

    @Override // plc
    public final CharSequence g(int i) {
        return ((v81) this.f.f.get(i)).a;
    }

    @Override // plc
    public final int h(int i) {
        return ((v81) this.f.f.get(i)).b;
    }
}
