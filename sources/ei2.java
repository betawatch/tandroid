// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei2 implements re, sbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii2 b;

    public /* synthetic */ ei2(ii2 ii2Var, byte b) {
        this.a = b;
        this.b = ii2Var;
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.m0((v6f) obj, (View) obj2);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ii2 ii2Var = this.b;
        switch (b) {
            case 0:
                ii2Var.n0();
                break;
            case 1:
                ii2Var.finishFragment();
                break;
            default:
                ii2Var.n0();
                break;
        }
    }
}
