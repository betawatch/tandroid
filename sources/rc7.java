// default package

import android.util.Pair;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class rc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc7 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ in6 d;
    public final /* synthetic */ b67 e;

    public /* synthetic */ rc7(tc7 tc7Var, Pair pair, in6 in6Var, b67 b67Var, byte b) {
        this.a = b;
        this.b = tc7Var;
        this.c = pair;
        this.d = in6Var;
        this.e = b67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b67 b67Var = this.e;
        in6 in6Var = this.d;
        Pair pair = this.c;
        tc7 tc7Var = this.b;
        switch (b) {
            case 0:
                tc7Var.b.i.t(((Integer) pair.first).intValue(), (jc7) pair.second, in6Var, b67Var);
                break;
            default:
                tc7Var.b.i.v(((Integer) pair.first).intValue(), (jc7) pair.second, in6Var, b67Var);
                break;
        }
    }
}
