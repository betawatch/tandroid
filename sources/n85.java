// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n85 implements ed, thc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o85 b;

    public /* synthetic */ n85(o85 o85Var, byte b) {
        this.a = b;
        this.b = o85Var;
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hdc hdcVar = (hdc) obj;
        o85 o85Var = this.b;
        if (o85Var.c.h(hdcVar)) {
            return;
        }
        int i = hdcVar.d;
        if (i == 2 || hdcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", o85Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            o85Var.presentFragment(new ov1(bundle));
            return;
        }
        if (i == 1) {
            o85Var.r = !o85Var.r;
            o85Var.b.g3.O(true);
            o85Var.Z(true);
        } else {
            if (i == 3) {
                g51 g51Var = o85Var.c;
                o85Var.s = true;
                g51Var.h = true;
                o85Var.b.g3.O(true);
                o85Var.Z(true);
                return;
            }
            if (i == 4) {
                g51 g51Var2 = o85Var.c;
                o85Var.s = false;
                g51Var2.h = false;
                o85Var.b.g3.O(true);
                o85Var.Z(true);
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        o85 o85Var = this.b;
        switch (b) {
            case 0:
                o85Var.c0();
                break;
            default:
                o85Var.finishFragment();
                break;
        }
    }
}
