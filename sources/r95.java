// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r95 implements nd, dkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s95 b;

    public /* synthetic */ r95(s95 s95Var, byte b) {
        this.a = b;
        this.b = s95Var;
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        rfc rfcVar = (rfc) obj;
        s95 s95Var = this.b;
        if (s95Var.c.h(rfcVar)) {
            return;
        }
        int i = rfcVar.d;
        if (i == 2 || rfcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", s95Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            s95Var.presentFragment(new bw1(bundle));
            return;
        }
        if (i == 1) {
            s95Var.r = !s95Var.r;
            s95Var.b.g3.O(true);
            s95Var.Z(true);
        } else {
            if (i == 3) {
                t51 t51Var = s95Var.c;
                s95Var.s = true;
                t51Var.h = true;
                s95Var.b.g3.O(true);
                s95Var.Z(true);
                return;
            }
            if (i == 4) {
                t51 t51Var2 = s95Var.c;
                s95Var.s = false;
                t51Var2.h = false;
                s95Var.b.g3.O(true);
                s95Var.Z(true);
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        s95 s95Var = this.b;
        switch (b) {
            case 0:
                s95Var.c0();
                break;
            default:
                s95Var.finishFragment();
                break;
        }
    }
}
