// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bu0 extends krf {
    public final cu0[] a = new cu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ b89 c;
    public final /* synthetic */ du0 d;

    public bu0(du0 du0Var, Context context, b89 b89Var) {
        this.d = du0Var;
        this.b = context;
        this.c = b89Var;
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // krf
    public final View d(int i) {
        cu0[] cu0VarArr = this.a;
        if (cu0VarArr[i] == null) {
            cu0VarArr[i] = new cu0(this.d, this.b, i);
        }
        return cu0VarArr[i];
    }

    @Override // krf
    public final int e() {
        return this.a.length;
    }

    @Override // krf
    public final CharSequence g(int i) {
        return md6.M0(i == 1 ? 2131744327 : i == 2 ? 2131744326 : 2131744328, null);
    }

    @Override // krf
    public final int h(int i) {
        return i;
    }
}
