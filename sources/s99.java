// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t99 b;

    public /* synthetic */ s99(t99 t99Var, byte b) {
        this.a = b;
        this.b = t99Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t99 t99Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = t99Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((w99) sparseArray.valueAt(i)).getClass();
                    w99.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                z99 z99Var = t99Var.r;
                if (z99Var.H == t99Var) {
                    z99Var.p();
                    break;
                }
                break;
        }
    }
}
