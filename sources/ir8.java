// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir8 implements vd, elc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr8 b;

    public /* synthetic */ ir8(jr8 jr8Var, byte b) {
        this.a = b;
        this.b = jr8Var;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((sgc) obj).d == 1) {
            ktb ktbVar = (ktb) view;
            boolean z = !ktbVar.e.h;
            jr8 jr8Var = this.b;
            jr8Var.n = z;
            ktbVar.setChecked(z);
            jr8Var.d.h3.O(true);
            jr8Var.Z(true);
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        jr8 jr8Var = this.b;
        switch (b) {
            case 0:
                jr8Var.d0();
                break;
            default:
                jr8Var.finishFragment();
                break;
        }
    }
}
