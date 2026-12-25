// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz8 implements we, axc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz8 b;

    public /* synthetic */ jz8(kz8 kz8Var, byte b) {
        this.a = b;
        this.b = kz8Var;
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((yrc) obj).d == 1) {
            a4c a4cVar = (a4c) view;
            boolean z = !a4cVar.e.h;
            kz8 kz8Var = this.b;
            kz8Var.n = z;
            a4cVar.setChecked(z);
            kz8Var.d.j3.O(true);
            kz8Var.g0(true);
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                kz8Var.k0();
                break;
            default:
                kz8Var.finishFragment();
                break;
        }
    }
}
