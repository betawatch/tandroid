// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class es2 implements cge, dge, v68, ds7 {
    public final /* synthetic */ hs2 a;

    public /* synthetic */ es2(hs2 hs2Var) {
        this.a = hs2Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        r26 f = h8fVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return h8f.b;
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.l0(zaeVar, view));
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.k0((zae) obj);
    }

    @Override // ds7
    public final void p(boolean z) {
        hs2 hs2Var = this.a;
        hs2Var.finishFragment();
        hs2Var.getNotificationCenter().k(q28.L2, Long.valueOf(-hs2Var.c), null, hs2Var.M, Boolean.valueOf(z));
    }
}
