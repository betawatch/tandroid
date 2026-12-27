// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pv0 extends ine {
    public final qv0[] a = new qv0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ sn9 c;
    public final /* synthetic */ rv0 d;

    public pv0(rv0 rv0Var, Context context, sn9 sn9Var) {
        this.d = rv0Var;
        this.b = context;
        this.c = sn9Var;
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // ine
    public final View d(int i) {
        qv0[] qv0VarArr = this.a;
        if (qv0VarArr[i] == null) {
            qv0VarArr[i] = new qv0(this.d, this.b, i);
        }
        return qv0VarArr[i];
    }

    @Override // ine
    public final int e() {
        return this.a.length;
    }

    @Override // ine
    public final CharSequence g(int i) {
        return oo6.M0(i == 1 ? 2131744372 : i == 2 ? 2131744371 : 2131744373, null);
    }

    @Override // ine
    public final int h(int i) {
        return i;
    }
}
