// default package

import android.util.Pair;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k27 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ j27(k27 k27Var, Pair pair, byte b) {
        this.a = b;
        this.b = k27Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        k27 k27Var = this.b;
        switch (b) {
            case 0:
                k27Var.b.i.I(((Integer) pair.first).intValue(), (a27) pair.second);
                break;
            default:
                k27Var.b.i.y(((Integer) pair.first).intValue(), (a27) pair.second);
                break;
        }
    }
}
