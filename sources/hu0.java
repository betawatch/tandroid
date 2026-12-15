// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hu0 extends nsc {
    public final iu0[] a = new iu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ dg9 c;
    public final /* synthetic */ ju0 d;

    public hu0(ju0 ju0Var, Context context, dg9 dg9Var) {
        this.d = ju0Var;
        this.b = context;
        this.c = dg9Var;
    }

    @Override // nsc
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // nsc
    public final View d(int i) {
        iu0[] iu0VarArr = this.a;
        if (iu0VarArr[i] == null) {
            iu0VarArr[i] = new iu0(this.d, this.b, i);
        }
        return iu0VarArr[i];
    }

    @Override // nsc
    public final int e() {
        return this.a.length;
    }

    @Override // nsc
    public final CharSequence g(int i) {
        return fi6.M0(i == 1 ? 2131744479 : i == 2 ? 2131744478 : 2131744480, null);
    }

    @Override // nsc
    public final int h(int i) {
        return i;
    }
}
