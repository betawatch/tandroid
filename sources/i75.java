// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i75 implements fe, pfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j75 b;

    public /* synthetic */ i75(j75 j75Var, byte b) {
        this.a = b;
        this.b = j75Var;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ebc ebcVar = (ebc) obj;
        j75 j75Var = this.b;
        if (j75Var.c.h(ebcVar)) {
            return;
        }
        int i = ebcVar.d;
        if (i == 2 || ebcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", j75Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            j75Var.presentFragment(new zv1(bundle));
            return;
        }
        if (i == 1) {
            j75Var.r = !j75Var.r;
            j75Var.b.g3.O(true);
            j75Var.Z(true);
        } else {
            if (i == 3) {
                u51 u51Var = j75Var.c;
                j75Var.s = true;
                u51Var.h = true;
                j75Var.b.g3.O(true);
                j75Var.Z(true);
                return;
            }
            if (i == 4) {
                u51 u51Var2 = j75Var.c;
                j75Var.s = false;
                u51Var2.h = false;
                j75Var.b.g3.O(true);
                j75Var.Z(true);
            }
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        j75 j75Var = this.b;
        switch (b) {
            case 0:
                j75Var.c0();
                break;
            default:
                j75Var.finishFragment();
                break;
        }
    }
}
