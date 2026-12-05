// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g81 extends dqc {
    public n8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ n25 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ tra e;
    public final /* synthetic */ v81 f;

    public g81(v81 v81Var, Context context, n25 n25Var, e eVar, tra traVar) {
        this.f = v81Var;
        this.b = context;
        this.c = n25Var;
        this.d = eVar;
        this.e = traVar;
    }

    @Override // dqc
    public final void b(View view, int i, int i2) {
        v81 v81Var = this.f;
        td9 a = v81Var.a(view);
        ArrayList arrayList = v81Var.f;
        a.setAdapter(((t81) arrayList.get(i)).c);
        if (((t81) arrayList.get(i)).b == 1 || ((t81) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new v95(3));
        } else {
            view.getContext();
            a.setLayoutManager(new g96());
        }
        a.setTag(Integer.valueOf(((t81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((t81) arrayList.get(i)).b));
        if (this.e != null) {
            ((wd9) v81Var.n).K(view);
        }
    }

    @Override // dqc
    public final View d(int i) {
        Context context = this.b;
        td9 td9Var = new td9(context, null);
        n25 n25Var = this.c;
        if (n25Var != null) {
            n25Var.b(td9Var);
        }
        yd3 yd3Var = (yd3) td9Var.getItemAnimator();
        yd3Var.C = false;
        yd3Var.m = false;
        td9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && n25Var != null) {
            td9Var.setSections(false);
        }
        td9Var.setCaptureSectionsDecoratorAllowed(true);
        v81 v81Var = this.f;
        if (i == 1) {
            td9Var.setPadding(pl.M(2.0f), 0, 0, v81Var.w);
        } else {
            td9Var.setPadding(0, 0, 0, v81Var.w);
        }
        td9Var.setOnItemClickListener(new f81(this, td9Var));
        td9Var.setOnItemLongClickListener(new qe((Object) this, (Object) td9Var, (Object) this.d, (byte) 9));
        return this.e == null ? td9Var : new u81(td9Var, context);
    }

    @Override // dqc
    public final int e() {
        return this.f.f.size();
    }

    @Override // dqc
    public final int f(int i) {
        return ((t81) this.f.f.get(i)).b;
    }

    @Override // dqc
    public final CharSequence g(int i) {
        return ((t81) this.f.f.get(i)).a;
    }

    @Override // dqc
    public final int h(int i) {
        return ((t81) this.f.f.get(i)).b;
    }
}
