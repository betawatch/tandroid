// default package

import android.util.Pair;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class h37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j37 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ pd6 d;
    public final /* synthetic */ nw6 e;

    public /* synthetic */ h37(j37 j37Var, Pair pair, pd6 pd6Var, nw6 nw6Var, byte b) {
        this.a = b;
        this.b = j37Var;
        this.c = pair;
        this.d = pd6Var;
        this.e = nw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nw6 nw6Var = this.e;
        pd6 pd6Var = this.d;
        Pair pair = this.c;
        j37 j37Var = this.b;
        switch (b) {
            case 0:
                j37Var.b.i.s(((Integer) pair.first).intValue(), (z27) pair.second, pd6Var, nw6Var);
                break;
            default:
                j37Var.b.i.u(((Integer) pair.first).intValue(), (z27) pair.second, pd6Var, nw6Var);
                break;
        }
    }
}
