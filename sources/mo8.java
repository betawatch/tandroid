// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo8 implements md, nic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no8 b;

    public /* synthetic */ mo8(no8 no8Var, byte b) {
        this.a = b;
        this.b = no8Var;
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((bec) obj).d == 1) {
            tqb tqbVar = (tqb) view;
            boolean z = !tqbVar.e.h;
            no8 no8Var = this.b;
            no8Var.n = z;
            tqbVar.setChecked(z);
            no8Var.d.g3.O(true);
            no8Var.Z(true);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        no8 no8Var = this.b;
        switch (b) {
            case 0:
                no8Var.d0();
                break;
            default:
                no8Var.finishFragment();
                break;
        }
    }
}
