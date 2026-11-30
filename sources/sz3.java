// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a34 b;

    public /* synthetic */ sz3(a34 a34Var, byte b) {
        this.a = b;
        this.b = a34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a34 a34Var = this.b;
        switch (b) {
            case 0:
                a34Var.Y(false);
                a34Var.C();
                break;
            case 1:
                k14 k14Var = a34Var.S;
                if (k14Var != null) {
                    k14Var.F(true);
                    break;
                }
                break;
            case 2:
                b24 b24Var = a34Var.u1;
                if (b24Var != null) {
                    b24Var.s(a34Var.S.h);
                    break;
                }
                break;
            case 3:
                ArrayList<o14> emojipacks = a34Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = a34Var.S.s;
                        char[] cArr = vx3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        a34Var.Q.F0();
                        a34Var.U(i2);
                        a34Var.E(i2, hl.M(-9.0f));
                        a34Var.j(0, null);
                    }
                }
                break;
            case 4:
                b24 b24Var2 = a34Var.u1;
                if (b24Var2 != null) {
                    b24Var2.p();
                    break;
                }
                break;
            default:
                a34Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", wec.h(a34Var.d1).e());
                a34Var.Z1.presentFragment(new z04(bundle));
                break;
        }
    }
}
