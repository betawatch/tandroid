// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh5 implements we, axc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th5 b;

    public /* synthetic */ sh5(th5 th5Var, byte b) {
        this.a = b;
        this.b = th5Var;
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yrc yrcVar = (yrc) obj;
        th5 th5Var = this.b;
        if (th5Var.c.h(yrcVar)) {
            return;
        }
        int i = yrcVar.d;
        if (i == 2 || yrcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", th5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            th5Var.presentFragment(new wx1(bundle));
            return;
        }
        if (i == 1) {
            th5Var.r = !th5Var.r;
            th5Var.b.j3.O(true);
            th5Var.g0(true);
        } else {
            if (i == 3) {
                s71 s71Var = th5Var.c;
                th5Var.s = true;
                s71Var.h = true;
                th5Var.b.j3.O(true);
                th5Var.g0(true);
                return;
            }
            if (i == 4) {
                s71 s71Var2 = th5Var.c;
                th5Var.s = false;
                s71Var2.h = false;
                th5Var.b.j3.O(true);
                th5Var.g0(true);
            }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        th5 th5Var = this.b;
        switch (b) {
            case 0:
                th5Var.j0();
                break;
            default:
                th5Var.finishFragment();
                break;
        }
    }
}
