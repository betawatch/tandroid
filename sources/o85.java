// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o85 implements ed, qhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p85 b;

    public /* synthetic */ o85(p85 p85Var, byte b) {
        this.a = b;
        this.b = p85Var;
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        fdc fdcVar = (fdc) obj;
        p85 p85Var = this.b;
        if (p85Var.c.h(fdcVar)) {
            return;
        }
        int i = fdcVar.d;
        if (i == 2 || fdcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", p85Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            p85Var.presentFragment(new ov1(bundle));
            return;
        }
        if (i == 1) {
            p85Var.r = !p85Var.r;
            p85Var.b.g3.O(true);
            p85Var.Y(true);
        } else {
            if (i == 3) {
                g51 g51Var = p85Var.c;
                p85Var.s = true;
                g51Var.h = true;
                p85Var.b.g3.O(true);
                p85Var.Y(true);
                return;
            }
            if (i == 4) {
                g51 g51Var2 = p85Var.c;
                p85Var.s = false;
                g51Var2.h = false;
                p85Var.b.g3.O(true);
                p85Var.Y(true);
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        p85 p85Var = this.b;
        switch (b) {
            case 0:
                p85Var.b0();
                break;
            default:
                p85Var.finishFragment();
                break;
        }
    }
}
