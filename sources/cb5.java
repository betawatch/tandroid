// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb5 implements vd, elc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db5 b;

    public /* synthetic */ cb5(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sgc sgcVar = (sgc) obj;
        db5 db5Var = this.b;
        if (db5Var.c.h(sgcVar)) {
            return;
        }
        int i = sgcVar.d;
        if (i == 2 || sgcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", db5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            db5Var.presentFragment(new kw1(bundle));
            return;
        }
        if (i == 1) {
            db5Var.r = !db5Var.r;
            db5Var.b.h3.O(true);
            db5Var.Z(true);
        } else {
            if (i == 3) {
                d61 d61Var = db5Var.c;
                db5Var.s = true;
                d61Var.h = true;
                db5Var.b.h3.O(true);
                db5Var.Z(true);
                return;
            }
            if (i == 4) {
                d61 d61Var2 = db5Var.c;
                db5Var.s = false;
                d61Var2.h = false;
                db5Var.b.h3.O(true);
                db5Var.Z(true);
            }
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                db5Var.c0();
                break;
            default:
                db5Var.finishFragment();
                break;
        }
    }
}
