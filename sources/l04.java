// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t34 b;

    public /* synthetic */ l04(t34 t34Var, byte b) {
        this.a = b;
        this.b = t34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t34 t34Var = this.b;
        switch (b) {
            case 0:
                t34Var.Y(false);
                t34Var.C();
                break;
            case 1:
                d24 d24Var = t34Var.S;
                if (d24Var != null) {
                    d24Var.F(true);
                    break;
                }
                break;
            case 2:
                u24 u24Var = t34Var.u1;
                if (u24Var != null) {
                    u24Var.s(t34Var.S.h);
                    break;
                }
                break;
            case 3:
                ArrayList<h24> emojipacks = t34Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = t34Var.S.s;
                        char[] cArr = py3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        t34Var.Q.E0();
                        t34Var.U(i2);
                        t34Var.E(i2, hm.L(-9.0f));
                        t34Var.j(0, null);
                    }
                }
                break;
            case 4:
                u24 u24Var2 = t34Var.u1;
                if (u24Var2 != null) {
                    u24Var2.p();
                    break;
                }
                break;
            default:
                t34Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", aec.h(t34Var.d1).e());
                t34Var.Z1.presentFragment(new s14(bundle));
                break;
        }
    }
}
