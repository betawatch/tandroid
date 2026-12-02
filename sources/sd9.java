// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class sd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ td9 b;

    public /* synthetic */ sd9(td9 td9Var, byte b) {
        this.a = b;
        this.b = td9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        td9 td9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = td9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((wd9) sparseArray.valueAt(i)).getClass();
                    wd9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                zd9 zd9Var = td9Var.r;
                if (zd9Var.E == td9Var) {
                    zd9Var.p();
                    break;
                }
                break;
        }
    }
}
