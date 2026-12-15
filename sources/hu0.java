// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hu0 extends xsc {
    public final iu0[] a = new iu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ hg9 c;
    public final /* synthetic */ ju0 d;

    public hu0(ju0 ju0Var, Context context, hg9 hg9Var) {
        this.d = ju0Var;
        this.b = context;
        this.c = hg9Var;
    }

    @Override // xsc
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // xsc
    public final View d(int i) {
        iu0[] iu0VarArr = this.a;
        if (iu0VarArr[i] == null) {
            iu0VarArr[i] = new iu0(this.d, this.b, i);
        }
        return iu0VarArr[i];
    }

    @Override // xsc
    public final int e() {
        return this.a.length;
    }

    @Override // xsc
    public final CharSequence g(int i) {
        return ii6.M0(i == 1 ? 2131744479 : i == 2 ? 2131744478 : 2131744480, null);
    }

    @Override // xsc
    public final int h(int i) {
        return i;
    }
}
