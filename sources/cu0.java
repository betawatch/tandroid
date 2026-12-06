// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cu0 extends kqc {
    public final du0[] a = new du0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ fe9 c;
    public final /* synthetic */ eu0 d;

    public cu0(eu0 eu0Var, Context context, fe9 fe9Var) {
        this.d = eu0Var;
        this.b = context;
        this.c = fe9Var;
    }

    @Override // kqc
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // kqc
    public final View d(int i) {
        du0[] du0VarArr = this.a;
        if (du0VarArr[i] == null) {
            du0VarArr[i] = new du0(this.d, this.b, i);
        }
        return du0VarArr[i];
    }

    @Override // kqc
    public final int e() {
        return this.a.length;
    }

    @Override // kqc
    public final CharSequence g(int i) {
        return fg6.M0(i == 1 ? 2131744518 : i == 2 ? 2131744517 : 2131744519, null);
    }

    @Override // kqc
    public final int h(int i) {
        return i;
    }
}
