// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq9 b;

    public /* synthetic */ iq9(jq9 jq9Var, byte b) {
        this.a = b;
        this.b = jq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = jq9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((mq9) sparseArray.valueAt(i)).getClass();
                    mq9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                pq9 pq9Var = jq9Var.r;
                if (pq9Var.H == jq9Var) {
                    pq9Var.p();
                    break;
                }
                break;
        }
    }
}
