// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c54 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i84 b;

    public /* synthetic */ c54(i84 i84Var, byte b) {
        this.a = b;
        this.b = i84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i84 i84Var = this.b;
        switch (b) {
            case 0:
                i84Var.X(false);
                i84Var.B();
                break;
            case 1:
                t64 t64Var = i84Var.V;
                if (t64Var != null) {
                    t64Var.F(true);
                    break;
                }
                break;
            case 2:
                j74 j74Var = i84Var.x1;
                if (j74Var != null) {
                    j74Var.s(i84Var.V.h);
                    break;
                }
                break;
            case 3:
                ArrayList<w64> emojipacks = i84Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = i84Var.V.s;
                        char[] cArr = f34.a;
                        int i2 = sparseIntArray.get(i + 8);
                        i84Var.T.I0();
                        i84Var.U(i2);
                        i84Var.D(i2, cm.M(-9.0f));
                        i84Var.j(0, null);
                    }
                }
                break;
            case 4:
                j74 j74Var2 = i84Var.x1;
                if (j74Var2 != null) {
                    j74Var2.p();
                    break;
                }
                break;
            default:
                i84Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ztc.h(i84Var.g1).e());
                i84Var.c2.presentFragment(new i64(bundle));
                break;
        }
    }
}
