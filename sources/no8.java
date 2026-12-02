// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no8 implements md, oic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo8 b;

    public /* synthetic */ no8(oo8 oo8Var, byte b) {
        this.a = b;
        this.b = oo8Var;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((cec) obj).d == 1) {
            uqb uqbVar = (uqb) view;
            boolean z = !uqbVar.e.h;
            oo8 oo8Var = this.b;
            oo8Var.n = z;
            uqbVar.setChecked(z);
            oo8Var.d.g3.O(true);
            oo8Var.Z(true);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        oo8 oo8Var = this.b;
        switch (b) {
            case 0:
                oo8Var.d0();
                break;
            default:
                oo8Var.finishFragment();
                break;
        }
    }
}
