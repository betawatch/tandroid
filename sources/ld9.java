// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ld9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md9 b;

    public /* synthetic */ ld9(md9 md9Var, byte b) {
        this.a = b;
        this.b = md9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        md9 md9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = md9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((pd9) sparseArray.valueAt(i)).getClass();
                    pd9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                sd9 sd9Var = md9Var.r;
                if (sd9Var.H == md9Var) {
                    sd9Var.p();
                    break;
                }
                break;
        }
    }
}
