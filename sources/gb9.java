// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb9 b;

    public /* synthetic */ gb9(hb9 hb9Var, byte b) {
        this.a = b;
        this.b = hb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hb9 hb9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = hb9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((kb9) sparseArray.valueAt(i)).getClass();
                    kb9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                nb9 nb9Var = hb9Var.r;
                if (nb9Var.E == hb9Var) {
                    nb9Var.p();
                    break;
                }
                break;
        }
    }
}
