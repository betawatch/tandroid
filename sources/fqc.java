// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fqc implements id9, jd9 {
    public final /* synthetic */ lqc a;

    public /* synthetic */ fqc(lqc lqcVar) {
        this.a = lqcVar;
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        zjc zjcVar = this.a.b;
        if (zjcVar == null) {
            return false;
        }
        return ((Boolean) zjcVar.g(Integer.valueOf(((jqc) view).a.a), view)).booleanValue();
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
    public final void f(float f, float f2, int i, View view) {
        lqc lqcVar = this.a;
        kqc kqcVar = lqcVar.E;
        if (kqcVar == null || kqcVar.b()) {
            jqc jqcVar = (jqc) view;
            if (i != lqcVar.G || lqcVar.E == null) {
                zjc zjcVar = lqcVar.m0;
                if (zjcVar == null || !((Boolean) zjcVar.g(Integer.valueOf(jqcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    lqcVar.e(jqcVar.a.a, i);
                }
            }
        }
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
