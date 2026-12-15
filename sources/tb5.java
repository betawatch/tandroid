// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb5 implements vd, omc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb5 b;

    public /* synthetic */ tb5(vb5 vb5Var, byte b) {
        this.a = b;
        this.b = vb5Var;
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zhc zhcVar = (zhc) obj;
        vb5 vb5Var = this.b;
        if (vb5Var.c.h(zhcVar)) {
            return;
        }
        int i = zhcVar.d;
        if (i == 2 || zhcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", vb5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            vb5Var.presentFragment(new gw1(bundle));
            return;
        }
        if (i == 1) {
            vb5Var.r = !vb5Var.r;
            vb5Var.b.h3.O(true);
            vb5Var.a0(true);
        } else {
            if (i == 3) {
                d61 d61Var = vb5Var.c;
                vb5Var.s = true;
                d61Var.h = true;
                vb5Var.b.h3.O(true);
                vb5Var.a0(true);
                return;
            }
            if (i == 4) {
                d61 d61Var2 = vb5Var.c;
                vb5Var.s = false;
                d61Var2.h = false;
                vb5Var.b.h3.O(true);
                vb5Var.a0(true);
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        vb5 vb5Var = this.b;
        switch (b) {
            case 0:
                vb5Var.d0();
                break;
            default:
                vb5Var.finishFragment();
                break;
        }
    }
}
