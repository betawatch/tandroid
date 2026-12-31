// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra5 implements te, wjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa5 b;

    public /* synthetic */ ra5(sa5 sa5Var, byte b) {
        this.a = b;
        this.b = sa5Var;
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        aff affVar = (aff) obj;
        sa5 sa5Var = this.b;
        if (sa5Var.c.h(affVar)) {
            return;
        }
        int i = affVar.d;
        if (i == 2 || affVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", sa5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            sa5Var.presentFragment(new wu1(bundle));
            return;
        }
        if (i == 1) {
            sa5Var.r = !sa5Var.r;
            sa5Var.b.j3.O(true);
            sa5Var.e0(true);
        } else {
            if (i == 3) {
                z51 z51Var = sa5Var.c;
                sa5Var.s = true;
                z51Var.h = true;
                sa5Var.b.j3.O(true);
                sa5Var.e0(true);
                return;
            }
            if (i == 4) {
                z51 z51Var2 = sa5Var.c;
                sa5Var.s = false;
                z51Var2.h = false;
                sa5Var.b.j3.O(true);
                sa5Var.e0(true);
            }
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        sa5 sa5Var = this.b;
        switch (b) {
            case 0:
                sa5Var.j0();
                break;
            default:
                sa5Var.finishFragment();
                break;
        }
    }
}
