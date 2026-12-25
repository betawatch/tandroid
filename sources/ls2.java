// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls2 implements axc, bxc, a78, hs7 {
    public final /* synthetic */ os2 a;

    public /* synthetic */ ls2(os2 os2Var) {
        this.a = os2Var;
    }

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(yrcVar, view));
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((yrc) obj);
    }

    @Override // hs7
    public final void p(boolean z) {
        os2 os2Var = this.a;
        os2Var.finishFragment();
        os2Var.getNotificationCenter().k(v28.L2, Long.valueOf(-os2Var.c), null, os2Var.M, Boolean.valueOf(z));
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        x26 f = ipdVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return ipd.b;
    }
}
