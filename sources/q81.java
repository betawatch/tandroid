// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q81 extends erc {
    public o8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ y35 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ cta e;
    public final /* synthetic */ g91 f;

    public q81(g91 g91Var, Context context, y35 y35Var, e eVar, cta ctaVar) {
        this.f = g91Var;
        this.b = context;
        this.c = y35Var;
        this.d = eVar;
        this.e = ctaVar;
    }

    @Override // erc
    public final void b(View view, int i, int i2) {
        g91 g91Var = this.f;
        hf9 a = g91Var.a(view);
        ArrayList arrayList = g91Var.f;
        a.setAdapter(((e91) arrayList.get(i)).c);
        if (((e91) arrayList.get(i)).b == 1 || ((e91) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new gb5(3));
        } else {
            view.getContext();
            a.setLayoutManager(new ra6());
        }
        a.setTag(Integer.valueOf(((e91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((e91) arrayList.get(i)).b));
        if (this.e != null) {
            ((kf9) g91Var.n).L(view);
        }
    }

    @Override // erc
    public final View d(int i) {
        Context context = this.b;
        hf9 hf9Var = new hf9(context, null);
        y35 y35Var = this.c;
        if (y35Var != null) {
            y35Var.b(hf9Var);
        }
        je3 je3Var = (je3) hf9Var.getItemAnimator();
        je3Var.C = false;
        je3Var.m = false;
        hf9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && y35Var != null) {
            hf9Var.setSections(false);
        }
        hf9Var.setCaptureSectionsDecoratorAllowed(true);
        g91 g91Var = this.f;
        if (i == 1) {
            hf9Var.setPadding(bm.M(2.0f), 0, 0, g91Var.w);
        } else {
            hf9Var.setPadding(0, 0, 0, g91Var.w);
        }
        hf9Var.setOnItemClickListener(new p81(this, hf9Var));
        hf9Var.setOnItemLongClickListener(new cf((Object) this, (Object) hf9Var, (Object) this.d, (byte) 9));
        return this.e == null ? hf9Var : new f91(hf9Var, context);
    }

    @Override // erc
    public final int e() {
        return this.f.f.size();
    }

    @Override // erc
    public final int f(int i) {
        return ((e91) this.f.f.get(i)).b;
    }

    @Override // erc
    public final CharSequence g(int i) {
        return ((e91) this.f.f.get(i)).a;
    }

    @Override // erc
    public final int h(int i) {
        return ((e91) this.f.f.get(i)).b;
    }
}
