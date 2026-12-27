// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c64 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i94 b;

    public /* synthetic */ c64(i94 i94Var, byte b) {
        this.a = b;
        this.b = i94Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i94 i94Var = this.b;
        switch (b) {
            case 0:
                i94Var.X(false);
                i94Var.B();
                break;
            case 1:
                t74 t74Var = i94Var.V;
                if (t74Var != null) {
                    t74Var.F(true);
                    break;
                }
                break;
            case 2:
                j84 j84Var = i94Var.x1;
                if (j84Var != null) {
                    j84Var.s(i94Var.V.h);
                    break;
                }
                break;
            case 3:
                ArrayList<w74> emojipacks = i94Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = i94Var.V.s;
                        char[] cArr = h44.a;
                        int i2 = sparseIntArray.get(i + 8);
                        i94Var.T.I0();
                        i94Var.U(i2);
                        i94Var.D(i2, an.M(-9.0f));
                        i94Var.j(0, null);
                    }
                }
                break;
            case 4:
                j84 j84Var2 = i94Var.x1;
                if (j84Var2 != null) {
                    j84Var2.p();
                    break;
                }
                break;
            default:
                i94Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", aee.h(i94Var.g1).e());
                i94Var.c2.presentFragment(new i74(bundle));
                break;
        }
    }
}
