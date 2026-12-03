// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i95 implements md, oic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j95 b;

    public /* synthetic */ i95(j95 j95Var, byte b) {
        this.a = b;
        this.b = j95Var;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        j95 j95Var = this.b;
        if (j95Var.c.h(cecVar)) {
            return;
        }
        int i = cecVar.d;
        if (i == 2 || cecVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", j95Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            j95Var.presentFragment(new bw1(bundle));
            return;
        }
        if (i == 1) {
            j95Var.r = !j95Var.r;
            j95Var.b.g3.O(true);
            j95Var.Z(true);
        } else {
            if (i == 3) {
                s51 s51Var = j95Var.c;
                j95Var.s = true;
                s51Var.h = true;
                j95Var.b.g3.O(true);
                j95Var.Z(true);
                return;
            }
            if (i == 4) {
                s51 s51Var2 = j95Var.c;
                j95Var.s = false;
                s51Var2.h = false;
                j95Var.b.g3.O(true);
                j95Var.Z(true);
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        j95 j95Var = this.b;
        switch (b) {
            case 0:
                j95Var.c0();
                break;
            default:
                j95Var.finishFragment();
                break;
        }
    }
}
