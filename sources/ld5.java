// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld5 implements re, sbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md5 b;

    public /* synthetic */ ld5(md5 md5Var, byte b) {
        this.a = b;
        this.b = md5Var;
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        v6f v6fVar = (v6f) obj;
        md5 md5Var = this.b;
        if (md5Var.c.h(v6fVar)) {
            return;
        }
        int i = v6fVar.d;
        if (i == 2 || v6fVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", md5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            md5Var.presentFragment(new yv1(bundle));
            return;
        }
        if (i == 1) {
            md5Var.r = !md5Var.r;
            md5Var.b.j3.O(true);
            md5Var.h0(true);
        } else {
            if (i == 3) {
                l61 l61Var = md5Var.c;
                md5Var.s = true;
                l61Var.h = true;
                md5Var.b.j3.O(true);
                md5Var.h0(true);
                return;
            }
            if (i == 4) {
                l61 l61Var2 = md5Var.c;
                md5Var.s = false;
                l61Var2.h = false;
                md5Var.b.j3.O(true);
                md5Var.h0(true);
            }
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        md5 md5Var = this.b;
        switch (b) {
            case 0:
                md5Var.k0();
                break;
            default:
                md5Var.finishFragment();
                break;
        }
    }
}
