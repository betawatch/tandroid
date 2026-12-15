// default package

import android.util.Pair;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class h67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j67 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ bh6 d;
    public final /* synthetic */ oz6 e;

    public /* synthetic */ h67(j67 j67Var, Pair pair, bh6 bh6Var, oz6 oz6Var, byte b) {
        this.a = b;
        this.b = j67Var;
        this.c = pair;
        this.d = bh6Var;
        this.e = oz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oz6 oz6Var = this.e;
        bh6 bh6Var = this.d;
        Pair pair = this.c;
        j67 j67Var = this.b;
        switch (b) {
            case 0:
                j67Var.b.i.s(((Integer) pair.first).intValue(), (z57) pair.second, bh6Var, oz6Var);
                break;
            default:
                j67Var.b.i.u(((Integer) pair.first).intValue(), (z57) pair.second, bh6Var, oz6Var);
                break;
        }
    }
}
