// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hu0 extends uqc {
    public final iu0[] a = new iu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ bf9 c;
    public final /* synthetic */ ju0 d;

    public hu0(ju0 ju0Var, Context context, bf9 bf9Var) {
        this.d = ju0Var;
        this.b = context;
        this.c = bf9Var;
    }

    @Override // uqc
    public final void b(View view, int i, int i2) {
        this.c.K(view);
    }

    @Override // uqc
    public final View d(int i) {
        iu0[] iu0VarArr = this.a;
        if (iu0VarArr[i] == null) {
            iu0VarArr[i] = new iu0(this.d, this.b, i);
        }
        return iu0VarArr[i];
    }

    @Override // uqc
    public final int e() {
        return this.a.length;
    }

    @Override // uqc
    public final CharSequence g(int i) {
        return jh6.M0(i == 1 ? 2131744495 : i == 2 ? 2131744494 : 2131744496, null);
    }

    @Override // uqc
    public final int h(int i) {
        return i;
    }
}
