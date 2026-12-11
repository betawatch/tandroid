// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y44 b;

    public /* synthetic */ r14(y44 y44Var, byte b) {
        this.a = b;
        this.b = y44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y44 y44Var = this.b;
        switch (b) {
            case 0:
                y44Var.Y(false);
                y44Var.C();
                break;
            case 1:
                i34 i34Var = y44Var.S;
                if (i34Var != null) {
                    i34Var.F(true);
                    break;
                }
                break;
            case 2:
                z34 z34Var = y44Var.u1;
                if (z34Var != null) {
                    z34Var.s(y44Var.S.h);
                    break;
                }
                break;
            case 3:
                ArrayList<m34> emojipacks = y44Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = y44Var.S.s;
                        char[] cArr = uz3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        y44Var.Q.G0();
                        y44Var.V(i2);
                        y44Var.E(i2, am.M(-9.0f));
                        y44Var.j(0, null);
                    }
                }
                break;
            case 4:
                z34 z34Var2 = y44Var.u1;
                if (z34Var2 != null) {
                    z34Var2.p();
                    break;
                }
                break;
            default:
                y44Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", djc.h(y44Var.d1).e());
                y44Var.Z1.presentFragment(new x24(bundle));
                break;
        }
    }
}
