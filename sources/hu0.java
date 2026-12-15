// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hu0 extends vsc {
    public final iu0[] a = new iu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ gg9 c;
    public final /* synthetic */ ju0 d;

    public hu0(ju0 ju0Var, Context context, gg9 gg9Var) {
        this.d = ju0Var;
        this.b = context;
        this.c = gg9Var;
    }

    @Override // vsc
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // vsc
    public final View d(int i) {
        iu0[] iu0VarArr = this.a;
        if (iu0VarArr[i] == null) {
            iu0VarArr[i] = new iu0(this.d, this.b, i);
        }
        return iu0VarArr[i];
    }

    @Override // vsc
    public final int e() {
        return this.a.length;
    }

    @Override // vsc
    public final CharSequence g(int i) {
        return hi6.M0(i == 1 ? 2131744479 : i == 2 ? 2131744478 : 2131744480, null);
    }

    @Override // vsc
    public final int h(int i) {
        return i;
    }
}
