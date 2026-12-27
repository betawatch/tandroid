// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d64 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j94 b;

    public /* synthetic */ d64(j94 j94Var, byte b) {
        this.a = b;
        this.b = j94Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j94 j94Var = this.b;
        switch (b) {
            case 0:
                j94Var.X(false);
                j94Var.B();
                break;
            case 1:
                u74 u74Var = j94Var.V;
                if (u74Var != null) {
                    u74Var.F(true);
                    break;
                }
                break;
            case 2:
                k84 k84Var = j94Var.x1;
                if (k84Var != null) {
                    k84Var.s(j94Var.V.h);
                    break;
                }
                break;
            case 3:
                ArrayList<x74> emojipacks = j94Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = j94Var.V.s;
                        char[] cArr = i44.a;
                        int i2 = sparseIntArray.get(i + 8);
                        j94Var.T.I0();
                        j94Var.U(i2);
                        j94Var.D(i2, an.M(-9.0f));
                        j94Var.j(0, null);
                    }
                }
                break;
            case 4:
                k84 k84Var2 = j94Var.x1;
                if (k84Var2 != null) {
                    k84Var2.p();
                    break;
                }
                break;
            default:
                j94Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", mfe.h(j94Var.g1).e());
                j94Var.c2.presentFragment(new j74(bundle));
                break;
        }
    }
}
