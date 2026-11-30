// default package

import android.util.Pair;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k27 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ rc6 d;
    public final /* synthetic */ pv6 e;

    public /* synthetic */ i27(k27 k27Var, Pair pair, rc6 rc6Var, pv6 pv6Var, byte b) {
        this.a = b;
        this.b = k27Var;
        this.c = pair;
        this.d = rc6Var;
        this.e = pv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pv6 pv6Var = this.e;
        rc6 rc6Var = this.d;
        Pair pair = this.c;
        k27 k27Var = this.b;
        switch (b) {
            case 0:
                k27Var.b.i.s(((Integer) pair.first).intValue(), (a27) pair.second, rc6Var, pv6Var);
                break;
            default:
                k27Var.b.i.u(((Integer) pair.first).intValue(), (a27) pair.second, rc6Var, pv6Var);
                break;
        }
    }
}
