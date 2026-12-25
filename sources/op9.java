// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class op9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp9 b;

    public /* synthetic */ op9(pp9 pp9Var, byte b) {
        this.a = b;
        this.b = pp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pp9 pp9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = pp9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((sp9) sparseArray.valueAt(i)).getClass();
                    sp9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                vp9 vp9Var = pp9Var.r;
                if (vp9Var.H == pp9Var) {
                    vp9Var.p();
                    break;
                }
                break;
        }
    }
}
