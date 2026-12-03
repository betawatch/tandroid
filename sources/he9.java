// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class he9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie9 b;

    public /* synthetic */ he9(ie9 ie9Var, byte b) {
        this.a = b;
        this.b = ie9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie9 ie9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = ie9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((le9) sparseArray.valueAt(i)).getClass();
                    le9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                oe9 oe9Var = ie9Var.r;
                if (oe9Var.E == ie9Var) {
                    oe9Var.p();
                    break;
                }
                break;
        }
    }
}
