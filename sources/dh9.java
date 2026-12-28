// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh9 b;

    public /* synthetic */ dh9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = eh9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((hh9) sparseArray.valueAt(i)).getClass();
                    hh9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                kh9 kh9Var = eh9Var.r;
                if (kh9Var.H == eh9Var) {
                    kh9Var.p();
                    break;
                }
                break;
        }
    }
}
