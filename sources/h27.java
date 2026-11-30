// default package

import android.util.Pair;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k27 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ pv6 d;

    public /* synthetic */ h27(k27 k27Var, Pair pair, pv6 pv6Var, byte b) {
        this.a = b;
        this.b = k27Var;
        this.c = pair;
        this.d = pv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pv6 pv6Var = this.d;
        Pair pair = this.c;
        k27 k27Var = this.b;
        switch (b) {
            case 0:
                qa3 qa3Var = k27Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                a27 a27Var = (a27) pair.second;
                a27Var.getClass();
                qa3Var.k(intValue, a27Var, pv6Var);
                break;
            default:
                k27Var.b.i.j(((Integer) pair.first).intValue(), (a27) pair.second, pv6Var);
                break;
        }
    }
}
