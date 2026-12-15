// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hu0 extends zsc {
    public final iu0[] a = new iu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ jg9 c;
    public final /* synthetic */ ju0 d;

    public hu0(ju0 ju0Var, Context context, jg9 jg9Var) {
        this.d = ju0Var;
        this.b = context;
        this.c = jg9Var;
    }

    @Override // zsc
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // zsc
    public final View d(int i) {
        iu0[] iu0VarArr = this.a;
        if (iu0VarArr[i] == null) {
            iu0VarArr[i] = new iu0(this.d, this.b, i);
        }
        return iu0VarArr[i];
    }

    @Override // zsc
    public final int e() {
        return this.a.length;
    }

    @Override // zsc
    public final CharSequence g(int i) {
        return ki6.M0(i == 1 ? 2131744479 : i == 2 ? 2131744478 : 2131744480, null);
    }

    @Override // zsc
    public final int h(int i) {
        return i;
    }
}
