// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p54 b;

    public /* synthetic */ h24(p54 p54Var, byte b) {
        this.a = b;
        this.b = p54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p54 p54Var = this.b;
        switch (b) {
            case 0:
                p54Var.Y(false);
                p54Var.C();
                break;
            case 1:
                z34 z34Var = p54Var.S;
                if (z34Var != null) {
                    z34Var.F(true);
                    break;
                }
                break;
            case 2:
                q44 q44Var = p54Var.u1;
                if (q44Var != null) {
                    q44Var.s(p54Var.S.h);
                    break;
                }
                break;
            case 3:
                ArrayList<d44> emojipacks = p54Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = p54Var.S.s;
                        char[] cArr = l04.a;
                        int i2 = sparseIntArray.get(i + 8);
                        p54Var.Q.H0();
                        p54Var.V(i2);
                        p54Var.F(i2, bm.M(-9.0f));
                        p54Var.j(0, null);
                    }
                }
                break;
            case 4:
                q44 q44Var2 = p54Var.u1;
                if (q44Var2 != null) {
                    q44Var2.p();
                    break;
                }
                break;
            default:
                p54Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", glc.h(p54Var.d1).e());
                p54Var.Z1.presentFragment(new o34(bundle));
                break;
        }
    }
}
