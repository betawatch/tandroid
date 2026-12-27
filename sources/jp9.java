// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp9 b;

    public /* synthetic */ jp9(kp9 kp9Var, byte b) {
        this.a = b;
        this.b = kp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kp9 kp9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = kp9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((np9) sparseArray.valueAt(i)).getClass();
                    np9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                qp9 qp9Var = kp9Var.r;
                if (qp9Var.H == kp9Var) {
                    qp9Var.p();
                    break;
                }
                break;
        }
    }
}
