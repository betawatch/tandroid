// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ai9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi9 b;

    public /* synthetic */ ai9(bi9 bi9Var, byte b) {
        this.a = b;
        this.b = bi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bi9 bi9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = bi9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((ei9) sparseArray.valueAt(i)).getClass();
                    ei9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                hi9 hi9Var = bi9Var.r;
                if (hi9Var.E == bi9Var) {
                    hi9Var.p();
                    break;
                }
                break;
        }
    }
}
