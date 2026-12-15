// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh9 b;

    public /* synthetic */ uh9(vh9 vh9Var, byte b) {
        this.a = b;
        this.b = vh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vh9 vh9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = vh9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((yh9) sparseArray.valueAt(i)).getClass();
                    yh9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                bi9 bi9Var = vh9Var.r;
                if (bi9Var.E == vh9Var) {
                    bi9Var.p();
                    break;
                }
                break;
        }
    }
}
