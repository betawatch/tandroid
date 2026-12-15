// default package

import android.util.Pair;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class i67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j67 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ i67(j67 j67Var, Pair pair, byte b) {
        this.a = b;
        this.b = j67Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        j67 j67Var = this.b;
        switch (b) {
            case 0:
                j67Var.b.i.I(((Integer) pair.first).intValue(), (z57) pair.second);
                break;
            default:
                j67Var.b.i.y(((Integer) pair.first).intValue(), (z57) pair.second);
                break;
        }
    }
}
