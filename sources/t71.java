// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class t71 extends tnc {
    public m8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ j15 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ xpa e;
    public final /* synthetic */ i81 f;

    public t71(i81 i81Var, Context context, j15 j15Var, e eVar, xpa xpaVar) {
        this.f = i81Var;
        this.b = context;
        this.c = j15Var;
        this.d = eVar;
        this.e = xpaVar;
    }

    @Override // tnc
    public final void b(View view, int i, int i2) {
        i81 i81Var = this.f;
        ub9 a = i81Var.a(view);
        ArrayList arrayList = i81Var.f;
        a.setAdapter(((g81) arrayList.get(i)).c);
        if (((g81) arrayList.get(i)).b == 1 || ((g81) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new r85(3));
        } else {
            view.getContext();
            a.setLayoutManager(new a86());
        }
        a.setTag(Integer.valueOf(((g81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((g81) arrayList.get(i)).b));
        if (this.e != null) {
            ((zb9) i81Var.n).L(view);
        }
    }

    @Override // tnc
    public final View d(int i) {
        Context context = this.b;
        ub9 ub9Var = new ub9(context, null);
        j15 j15Var = this.c;
        if (j15Var != null) {
            j15Var.b(ub9Var);
        }
        fd3 fd3Var = (fd3) ub9Var.getItemAnimator();
        fd3Var.C = false;
        fd3Var.m = false;
        ub9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && j15Var != null) {
            ub9Var.setSections(false);
        }
        ub9Var.setCaptureSectionsDecoratorAllowed(true);
        i81 i81Var = this.f;
        if (i == 1) {
            ub9Var.setPadding(gl.M(2.0f), 0, 0, i81Var.w);
        } else {
            ub9Var.setPadding(0, 0, 0, i81Var.w);
        }
        ub9Var.setOnItemClickListener(new s71(this, ub9Var));
        ub9Var.setOnItemLongClickListener(new he((Object) this, (Object) ub9Var, (Object) this.d, (byte) 9));
        return this.e == null ? ub9Var : new h81(ub9Var, context);
    }

    @Override // tnc
    public final int e() {
        return this.f.f.size();
    }

    @Override // tnc
    public final int f(int i) {
        return ((g81) this.f.f.get(i)).b;
    }

    @Override // tnc
    public final CharSequence g(int i) {
        return ((g81) this.f.f.get(i)).a;
    }

    @Override // tnc
    public final int h(int i) {
        return ((g81) this.f.f.get(i)).b;
    }
}
