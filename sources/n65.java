// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n65 implements ed, efc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o65 b;

    public /* synthetic */ n65(o65 o65Var, byte b) {
        this.a = b;
        this.b = o65Var;
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tac tacVar = (tac) obj;
        o65 o65Var = this.b;
        if (o65Var.c.h(tacVar)) {
            return;
        }
        int i = tacVar.d;
        if (i == 2 || tacVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", o65Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            o65Var.presentFragment(new cv1(bundle));
            return;
        }
        if (i == 1) {
            o65Var.r = !o65Var.r;
            o65Var.b.g3.O(true);
            o65Var.X(true);
        } else {
            if (i == 3) {
                v41 v41Var = o65Var.c;
                o65Var.s = true;
                v41Var.h = true;
                o65Var.b.g3.O(true);
                o65Var.X(true);
                return;
            }
            if (i == 4) {
                v41 v41Var2 = o65Var.c;
                o65Var.s = false;
                v41Var2.h = false;
                o65Var.b.g3.O(true);
                o65Var.X(true);
            }
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        o65 o65Var = this.b;
        switch (b) {
            case 0:
                o65Var.a0();
                break;
            default:
                o65Var.finishFragment();
                break;
        }
    }
}
