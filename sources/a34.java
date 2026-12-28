// default package

import android.os.Bundle;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t54 b;

    public /* synthetic */ a34(t54 t54Var, byte b) {
        this.a = b;
        this.b = t54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t54 t54Var = this.b;
        switch (b) {
            case 0:
                f44 f44Var = t54Var.V;
                if (f44Var != null) {
                    f44Var.F(true);
                    break;
                }
                break;
            case 1:
                v44 v44Var = t54Var.x1;
                if (v44Var != null) {
                    v44Var.r(t54Var.V.h);
                    break;
                }
                break;
            case 2:
                t54Var.X(false);
                t54Var.B();
                break;
            case 3:
                ArrayList<i44> emojipacks = t54Var.getEmojipacks();
                for (int i = 0; i < emojipacks.size(); i++) {
                    if (emojipacks.get(i).i) {
                        SparseIntArray sparseIntArray = t54Var.V.s;
                        char[] cArr = f14.a;
                        int i2 = sparseIntArray.get(i + 8);
                        t54Var.T.I0();
                        t54Var.U(i2);
                        t54Var.D(i2, nm.M(-9.0f));
                        t54Var.j(0, null);
                    }
                }
                break;
            case 4:
                v44 v44Var2 = t54Var.x1;
                if (v44Var2 != null) {
                    v44Var2.p();
                    break;
                }
                break;
            default:
                t54Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b6f.h(t54Var.g1).e());
                t54Var.c2.presentFragment(new y34(bundle));
                break;
        }
    }
}
