// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h95 implements md, nic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i95 b;

    public /* synthetic */ h95(i95 i95Var, byte b) {
        this.a = b;
        this.b = i95Var;
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bec becVar = (bec) obj;
        i95 i95Var = this.b;
        if (i95Var.c.h(becVar)) {
            return;
        }
        int i = becVar.d;
        if (i == 2 || becVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", i95Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            i95Var.presentFragment(new bw1(bundle));
            return;
        }
        if (i == 1) {
            i95Var.r = !i95Var.r;
            i95Var.b.g3.O(true);
            i95Var.Z(true);
        } else {
            if (i == 3) {
                s51 s51Var = i95Var.c;
                i95Var.s = true;
                s51Var.h = true;
                i95Var.b.g3.O(true);
                i95Var.Z(true);
                return;
            }
            if (i == 4) {
                s51 s51Var2 = i95Var.c;
                i95Var.s = false;
                s51Var2.h = false;
                i95Var.b.g3.O(true);
                i95Var.Z(true);
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        i95 i95Var = this.b;
        switch (b) {
            case 0:
                i95Var.c0();
                break;
            default:
                i95Var.finishFragment();
                break;
        }
    }
}
