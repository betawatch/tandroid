// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg9 b;

    public /* synthetic */ sg9(tg9 tg9Var, byte b) {
        this.a = b;
        this.b = tg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tg9 tg9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = tg9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((wg9) sparseArray.valueAt(i)).getClass();
                    wg9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                zg9 zg9Var = tg9Var.r;
                if (zg9Var.E == tg9Var) {
                    zg9Var.p();
                    break;
                }
                break;
        }
    }
}
