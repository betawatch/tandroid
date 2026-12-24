// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class oq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq9 b;

    public /* synthetic */ oq9(pq9 pq9Var, byte b) {
        this.a = b;
        this.b = pq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pq9 pq9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = pq9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((sq9) sparseArray.valueAt(i)).getClass();
                    sq9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                vq9 vq9Var = pq9Var.r;
                if (vq9Var.H == pq9Var) {
                    vq9Var.p();
                    break;
                }
                break;
        }
    }
}
