// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j81 extends krf {
    public o8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ n15 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ ria e;
    public final /* synthetic */ y81 f;

    public j81(y81 y81Var, Context context, n15 n15Var, e eVar, ria riaVar) {
        this.f = y81Var;
        this.b = context;
        this.c = n15Var;
        this.d = eVar;
        this.e = riaVar;
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
        y81 y81Var = this.f;
        a89 a = y81Var.a(view);
        ArrayList arrayList = y81Var.f;
        a.setAdapter(((w81) arrayList.get(i)).c);
        if (((w81) arrayList.get(i)).b == 1 || ((w81) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new z85(3));
        } else {
            view.getContext();
            a.setLayoutManager(new h66());
        }
        a.setTag(Integer.valueOf(((w81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((w81) arrayList.get(i)).b));
        if (this.e != null) {
            ((b89) y81Var.n).L(view);
        }
    }

    @Override // krf
    public final View d(int i) {
        Context context = this.b;
        a89 a89Var = new a89(context, null);
        n15 n15Var = this.c;
        if (n15Var != null) {
            n15Var.b(a89Var);
        }
        wb3 wb3Var = (wb3) a89Var.getItemAnimator();
        wb3Var.C = false;
        wb3Var.m = false;
        a89Var.setClipToPadding(false);
        if (i != 1 && i != 4 && n15Var != null) {
            a89Var.setSections(false);
        }
        a89Var.setCaptureSectionsDecoratorAllowed(true);
        y81 y81Var = this.f;
        if (i == 1) {
            a89Var.setPadding(pm.M(2.0f), 0, 0, y81Var.w);
        } else {
            a89Var.setPadding(0, 0, 0, y81Var.w);
        }
        a89Var.setOnItemClickListener(new i81(this, a89Var));
        a89Var.setOnItemLongClickListener(new eg((Object) this, (Object) a89Var, (Object) this.d, (byte) 9));
        return this.e == null ? a89Var : new x81(a89Var, context);
    }

    @Override // krf
    public final int e() {
        return this.f.f.size();
    }

    @Override // krf
    public final int f(int i) {
        return ((w81) this.f.f.get(i)).b;
    }

    @Override // krf
    public final CharSequence g(int i) {
        return ((w81) this.f.f.get(i)).a;
    }

    @Override // krf
    public final int h(int i) {
        return ((w81) this.f.f.get(i)).b;
    }
}
