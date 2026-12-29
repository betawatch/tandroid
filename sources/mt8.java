// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt8 implements re, sbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt8 b;

    public /* synthetic */ mt8(nt8 nt8Var, byte b) {
        this.a = b;
        this.b = nt8Var;
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((v6f) obj).d == 1) {
            tie tieVar = (tie) view;
            boolean z = !tieVar.e.h;
            nt8 nt8Var = this.b;
            nt8Var.n = z;
            tieVar.setChecked(z);
            nt8Var.d.j3.O(true);
            nt8Var.h0(true);
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        nt8 nt8Var = this.b;
        switch (b) {
            case 0:
                nt8Var.l0();
                break;
            default:
                nt8Var.finishFragment();
                break;
        }
    }
}
