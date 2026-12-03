// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j95 implements nd, oic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k95 b;

    public /* synthetic */ j95(k95 k95Var, byte b) {
        this.a = b;
        this.b = k95Var;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        k95 k95Var = this.b;
        if (k95Var.c.h(cecVar)) {
            return;
        }
        int i = cecVar.d;
        if (i == 2 || cecVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", k95Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            k95Var.presentFragment(new cw1(bundle));
            return;
        }
        if (i == 1) {
            k95Var.r = !k95Var.r;
            k95Var.b.g3.O(true);
            k95Var.Z(true);
        } else {
            if (i == 3) {
                t51 t51Var = k95Var.c;
                k95Var.s = true;
                t51Var.h = true;
                k95Var.b.g3.O(true);
                k95Var.Z(true);
                return;
            }
            if (i == 4) {
                t51 t51Var2 = k95Var.c;
                k95Var.s = false;
                t51Var2.h = false;
                k95Var.b.g3.O(true);
                k95Var.Z(true);
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        k95 k95Var = this.b;
        switch (b) {
            case 0:
                k95Var.c0();
                break;
            default:
                k95Var.finishFragment();
                break;
        }
    }
}
