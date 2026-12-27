// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh5 implements ve, cge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh5 b;

    public /* synthetic */ lh5(mh5 mh5Var, byte b) {
        this.a = b;
        this.b = mh5Var;
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zae zaeVar = (zae) obj;
        mh5 mh5Var = this.b;
        if (mh5Var.c.h(zaeVar)) {
            return;
        }
        int i = zaeVar.d;
        if (i == 2 || zaeVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", mh5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            mh5Var.presentFragment(new qx1(bundle));
            return;
        }
        if (i == 1) {
            mh5Var.r = !mh5Var.r;
            mh5Var.b.j3.O(true);
            mh5Var.h0(true);
        } else {
            if (i == 3) {
                n71 n71Var = mh5Var.c;
                mh5Var.s = true;
                n71Var.h = true;
                mh5Var.b.j3.O(true);
                mh5Var.h0(true);
                return;
            }
            if (i == 4) {
                n71 n71Var2 = mh5Var.c;
                mh5Var.s = false;
                n71Var2.h = false;
                mh5Var.b.j3.O(true);
                mh5Var.h0(true);
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        mh5 mh5Var = this.b;
        switch (b) {
            case 0:
                mh5Var.k0();
                break;
            default:
                mh5Var.finishFragment();
                break;
        }
    }
}
