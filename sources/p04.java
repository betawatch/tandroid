// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x34 b;

    public /* synthetic */ p04(x34 x34Var, byte b) {
        this.a = b;
        this.b = x34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x34 x34Var = this.b;
        switch (b) {
            case 0:
                x34Var.Y(false);
                x34Var.C();
                break;
            case 1:
                h24 h24Var = x34Var.S;
                if (h24Var != null) {
                    h24Var.F(true);
                    break;
                }
                break;
            case 2:
                y24 y24Var = x34Var.u1;
                if (y24Var != null) {
                    y24Var.s(x34Var.S.h);
                    break;
                }
                break;
            case 3:
                ArrayList<l24> emojipacks = x34Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = x34Var.S.s;
                        char[] cArr = ty3.a;
                        int i2 = sparseIntArray.get(i + 8);
                        x34Var.Q.G0();
                        x34Var.V(i2);
                        x34Var.F(i2, gl.M(-9.0f));
                        x34Var.j(0, null);
                    }
                }
                break;
            case 4:
                y24 y24Var2 = x34Var.u1;
                if (y24Var2 != null) {
                    y24Var2.p();
                    break;
                }
                break;
            default:
                x34Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", bgc.h(x34Var.d1).e());
                x34Var.Z1.presentFragment(new w14(bundle));
                break;
        }
    }
}
