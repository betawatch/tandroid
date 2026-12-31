// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eu0 extends mrf {
    public final fu0[] a = new fu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ tb9 c;
    public final /* synthetic */ gu0 d;

    public eu0(gu0 gu0Var, Context context, tb9 tb9Var) {
        this.d = gu0Var;
        this.b = context;
        this.c = tb9Var;
    }

    @Override // mrf
    public final void b(View view, int i, int i2) {
        this.c.K(view);
    }

    @Override // mrf
    public final View d(int i) {
        fu0[] fu0VarArr = this.a;
        if (fu0VarArr[i] == null) {
            fu0VarArr[i] = new fu0(this.d, this.b, i);
        }
        return fu0VarArr[i];
    }

    @Override // mrf
    public final int e() {
        return this.a.length;
    }

    @Override // mrf
    public final CharSequence g(int i) {
        return rf6.M0(i == 1 ? 2131744337 : i == 2 ? 2131744336 : 2131744338, null);
    }

    @Override // mrf
    public final int h(int i) {
        return i;
    }
}
