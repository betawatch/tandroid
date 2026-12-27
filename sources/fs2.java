// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs2 implements ohe, phe, s78, rs7 {
    public final /* synthetic */ is2 a;

    public /* synthetic */ fs2(is2 is2Var) {
        this.a = is2Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        t26 f = w9fVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return w9f.b;
    }

    @Override // phe
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.l0(lceVar, view));
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.k0((lce) obj);
    }

    @Override // rs7
    public final void p(boolean z) {
        is2 is2Var = this.a;
        is2Var.finishFragment();
        is2Var.getNotificationCenter().k(e38.L2, Long.valueOf(-is2Var.c), null, is2Var.M, Boolean.valueOf(z));
    }
}
