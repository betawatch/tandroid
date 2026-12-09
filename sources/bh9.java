// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch9 b;

    public /* synthetic */ bh9(ch9 ch9Var, byte b) {
        this.a = b;
        this.b = ch9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ch9 ch9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = ch9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((fh9) sparseArray.valueAt(i)).getClass();
                    fh9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                ih9 ih9Var = ch9Var.r;
                if (ih9Var.E == ch9Var) {
                    ih9Var.p();
                    break;
                }
                break;
        }
    }
}
