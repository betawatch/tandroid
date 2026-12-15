// default package

import android.util.Pair;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class g67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j67 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ oz6 d;

    public /* synthetic */ g67(j67 j67Var, Pair pair, oz6 oz6Var, byte b) {
        this.a = b;
        this.b = j67Var;
        this.c = pair;
        this.d = oz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oz6 oz6Var = this.d;
        Pair pair = this.c;
        j67 j67Var = this.b;
        switch (b) {
            case 0:
                zc3 zc3Var = j67Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                z57 z57Var = (z57) pair.second;
                z57Var.getClass();
                zc3Var.k(intValue, z57Var, oz6Var);
                break;
            default:
                j67Var.b.i.i(((Integer) pair.first).intValue(), (z57) pair.second, oz6Var);
                break;
        }
    }
}
