// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h64 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n94 b;

    public /* synthetic */ h64(n94 n94Var, byte b) {
        this.a = b;
        this.b = n94Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n94 n94Var = this.b;
        switch (b) {
            case 0:
                n94Var.X(false);
                n94Var.C();
                break;
            case 1:
                y74 y74Var = n94Var.V;
                if (y74Var != null) {
                    y74Var.F(true);
                    break;
                }
                break;
            case 2:
                o84 o84Var = n94Var.x1;
                if (o84Var != null) {
                    o84Var.s(n94Var.V.h);
                    break;
                }
                break;
            case 3:
                ArrayList<b84> emojipacks = n94Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = n94Var.V.s;
                        char[] cArr = l44.a;
                        int i2 = sparseIntArray.get(i + 8);
                        n94Var.T.I0();
                        n94Var.U(i2);
                        n94Var.E(i2, cn.M(-9.0f));
                        n94Var.j(0, null);
                    }
                }
                break;
            case 4:
                o84 o84Var2 = n94Var.x1;
                if (o84Var2 != null) {
                    o84Var2.p();
                    break;
                }
                break;
            default:
                n94Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yuc.h(n94Var.g1).e());
                n94Var.c2.presentFragment(new n74(bundle));
                break;
        }
    }
}
