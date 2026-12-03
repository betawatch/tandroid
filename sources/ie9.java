// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ie9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je9 b;

    public /* synthetic */ ie9(je9 je9Var, byte b) {
        this.a = b;
        this.b = je9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        je9 je9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = je9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((me9) sparseArray.valueAt(i)).getClass();
                    me9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                pe9 pe9Var = je9Var.r;
                if (pe9Var.E == je9Var) {
                    pe9Var.p();
                    break;
                }
                break;
        }
    }
}
