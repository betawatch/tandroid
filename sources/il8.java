// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class il8 implements ed, efc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kl8 b;

    public /* synthetic */ il8(kl8 kl8Var, byte b) {
        this.a = b;
        this.b = kl8Var;
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((tac) obj).d == 1) {
            lnb lnbVar = (lnb) view;
            boolean z = !lnbVar.e.h;
            kl8 kl8Var = this.b;
            kl8Var.n = z;
            lnbVar.setChecked(z);
            kl8Var.d.g3.O(true);
            kl8Var.X(true);
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        kl8 kl8Var = this.b;
        switch (b) {
            case 0:
                kl8Var.b0();
                break;
            default:
                kl8Var.finishFragment();
                break;
        }
    }
}
