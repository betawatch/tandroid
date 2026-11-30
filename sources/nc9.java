// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc9 b;

    public /* synthetic */ nc9(oc9 oc9Var, byte b) {
        this.a = b;
        this.b = oc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oc9 oc9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = oc9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((rc9) sparseArray.valueAt(i)).getClass();
                    rc9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                uc9 uc9Var = oc9Var.r;
                if (uc9Var.E == oc9Var) {
                    uc9Var.p();
                    break;
                }
                break;
        }
    }
}
