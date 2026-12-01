// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t71 extends pnc {
    public m8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ k15 c;
    public final /* synthetic */ e d;
    public final /* synthetic */ wpa e;
    public final /* synthetic */ i81 f;

    public t71(i81 i81Var, Context context, k15 k15Var, e eVar, wpa wpaVar) {
        this.f = i81Var;
        this.b = context;
        this.c = k15Var;
        this.d = eVar;
        this.e = wpaVar;
    }

    @Override // pnc
    public final void b(View view, int i, int i2) {
        i81 i81Var = this.f;
        tb9 a = i81Var.a(view);
        ArrayList arrayList = i81Var.f;
        a.setAdapter(((g81) arrayList.get(i)).c);
        if (((g81) arrayList.get(i)).b == 1 || ((g81) arrayList.get(i)).b == 4) {
            view.getContext();
            a.setLayoutManager(new s85(3));
        } else {
            view.getContext();
            a.setLayoutManager(new b86());
        }
        a.setTag(Integer.valueOf(((g81) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((g81) arrayList.get(i)).b));
        if (this.e != null) {
            ((yb9) i81Var.n).L(view);
        }
    }

    @Override // pnc
    public final View d(int i) {
        Context context = this.b;
        tb9 tb9Var = new tb9(context, null);
        k15 k15Var = this.c;
        if (k15Var != null) {
            k15Var.b(tb9Var);
        }
        fd3 fd3Var = (fd3) tb9Var.getItemAnimator();
        fd3Var.C = false;
        fd3Var.m = false;
        tb9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && k15Var != null) {
            tb9Var.setSections(false);
        }
        tb9Var.setCaptureSectionsDecoratorAllowed(true);
        i81 i81Var = this.f;
        if (i == 1) {
            tb9Var.setPadding(gl.M(2.0f), 0, 0, i81Var.w);
        } else {
            tb9Var.setPadding(0, 0, 0, i81Var.w);
        }
        tb9Var.setOnItemClickListener(new s71(this, tb9Var));
        tb9Var.setOnItemLongClickListener(new he((Object) this, (Object) tb9Var, (Object) this.d, (byte) 9));
        return this.e == null ? tb9Var : new h81(tb9Var, context);
    }

    @Override // pnc
    public final int e() {
        return this.f.f.size();
    }

    @Override // pnc
    public final int f(int i) {
        return ((g81) this.f.f.get(i)).b;
    }

    @Override // pnc
    public final CharSequence g(int i) {
        return ((g81) this.f.f.get(i)).a;
    }

    @Override // pnc
    public final int h(int i) {
        return ((g81) this.f.f.get(i)).b;
    }
}
