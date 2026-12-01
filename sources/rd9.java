// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd9 b;

    public /* synthetic */ rd9(sd9 sd9Var, byte b) {
        this.a = b;
        this.b = sd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sd9 sd9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = sd9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((vd9) sparseArray.valueAt(i)).getClass();
                    vd9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                yd9 yd9Var = sd9Var.r;
                if (yd9Var.E == sd9Var) {
                    yd9Var.p();
                    break;
                }
                break;
        }
    }
}
