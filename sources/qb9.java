// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb9 b;

    public /* synthetic */ qb9(rb9 rb9Var, byte b) {
        this.a = b;
        this.b = rb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rb9 rb9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = rb9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((ub9) sparseArray.valueAt(i)).getClass();
                    ub9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                xb9 xb9Var = rb9Var.r;
                if (xb9Var.E == rb9Var) {
                    xb9Var.p();
                    break;
                }
                break;
        }
    }
}
