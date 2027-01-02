// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d24 b;

    public /* synthetic */ rz3(d24 d24Var, byte b) {
        this.a = b;
        this.b = d24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d24 d24Var = this.b;
        switch (b) {
            case 0:
                u04 u04Var = d24Var.V;
                if (u04Var != null) {
                    u04Var.F(true);
                    break;
                }
                break;
            case 1:
                i14 i14Var = d24Var.x1;
                if (i14Var != null) {
                    i14Var.W1(d24Var.V.h);
                    break;
                }
                break;
            case 2:
                d24Var.X(false);
                d24Var.B();
                break;
            case 3:
                ArrayList<x04> emojipacks = d24Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = d24Var.V.s;
                        char[] cArr = cy3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        d24Var.T.I0();
                        d24Var.U(i2);
                        d24Var.D(i2, pm.M(-9.0f));
                        d24Var.j(0, null);
                    }
                }
                break;
            case 4:
                i14 i14Var2 = d24Var.x1;
                if (i14Var2 != null) {
                    i14Var2.B1();
                    break;
                }
                break;
            default:
                d24Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yhf.h(d24Var.g1).e());
                d24Var.c2.presentFragment(new o04(bundle));
                break;
        }
    }
}
