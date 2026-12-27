// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pv0 extends xoe {
    public final qv0[] a = new qv0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ ro9 c;
    public final /* synthetic */ rv0 d;

    public pv0(rv0 rv0Var, Context context, ro9 ro9Var) {
        this.d = rv0Var;
        this.b = context;
        this.c = ro9Var;
    }

    @Override // xoe
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // xoe
    public final View d(int i) {
        qv0[] qv0VarArr = this.a;
        if (qv0VarArr[i] == null) {
            qv0VarArr[i] = new qv0(this.d, this.b, i);
        }
        return qv0VarArr[i];
    }

    @Override // xoe
    public final int e() {
        return this.a.length;
    }

    @Override // xoe
    public final CharSequence g(int i) {
        return qo6.M0(i == 1 ? 2131744372 : i == 2 ? 2131744371 : 2131744373, null);
    }

    @Override // xoe
    public final int h(int i) {
        return i;
    }
}
