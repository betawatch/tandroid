// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of9 b;

    public /* synthetic */ nf9(of9 of9Var, byte b) {
        this.a = b;
        this.b = of9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        of9 of9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = of9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((rf9) sparseArray.valueAt(i)).getClass();
                    rf9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                uf9 uf9Var = of9Var.r;
                if (uf9Var.E == of9Var) {
                    uf9Var.p();
                    break;
                }
                break;
        }
    }
}
