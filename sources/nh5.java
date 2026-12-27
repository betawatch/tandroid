// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh5 implements ve, ohe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh5 b;

    public /* synthetic */ nh5(oh5 oh5Var, byte b) {
        this.a = b;
        this.b = oh5Var;
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lce lceVar = (lce) obj;
        oh5 oh5Var = this.b;
        if (oh5Var.c.h(lceVar)) {
            return;
        }
        int i = lceVar.d;
        if (i == 2 || lceVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", oh5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            oh5Var.presentFragment(new rx1(bundle));
            return;
        }
        if (i == 1) {
            oh5Var.r = !oh5Var.r;
            oh5Var.b.j3.O(true);
            oh5Var.h0(true);
        } else {
            if (i == 3) {
                o71 o71Var = oh5Var.c;
                oh5Var.s = true;
                o71Var.h = true;
                oh5Var.b.j3.O(true);
                oh5Var.h0(true);
                return;
            }
            if (i == 4) {
                o71 o71Var2 = oh5Var.c;
                oh5Var.s = false;
                o71Var2.h = false;
                oh5Var.b.j3.O(true);
                oh5Var.h0(true);
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        oh5 oh5Var = this.b;
        switch (b) {
            case 0:
                oh5Var.k0();
                break;
            default:
                oh5Var.finishFragment();
                break;
        }
    }
}
