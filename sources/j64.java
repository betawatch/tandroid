// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j64 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p94 b;

    public /* synthetic */ j64(p94 p94Var, byte b) {
        this.a = b;
        this.b = p94Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p94 p94Var = this.b;
        switch (b) {
            case 0:
                p94Var.X(false);
                p94Var.C();
                break;
            case 1:
                a84 a84Var = p94Var.V;
                if (a84Var != null) {
                    a84Var.F(true);
                    break;
                }
                break;
            case 2:
                q84 q84Var = p94Var.x1;
                if (q84Var != null) {
                    q84Var.s(p94Var.V.h);
                    break;
                }
                break;
            case 3:
                ArrayList<d84> emojipacks = p94Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = p94Var.V.s;
                        char[] cArr = n44.a;
                        int i2 = sparseIntArray.get(i + 8);
                        p94Var.T.I0();
                        p94Var.U(i2);
                        p94Var.E(i2, cn.M(-9.0f));
                        p94Var.j(0, null);
                    }
                }
                break;
            case 4:
                q84 q84Var2 = p94Var.x1;
                if (q84Var2 != null) {
                    q84Var2.p();
                    break;
                }
                break;
            default:
                p94Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", hwc.h(p94Var.g1).e());
                p94Var.c2.presentFragment(new p74(bundle));
                break;
        }
    }
}
