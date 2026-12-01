// default package

import android.util.Pair;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class i37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j37 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ i37(j37 j37Var, Pair pair, byte b) {
        this.a = b;
        this.b = j37Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        j37 j37Var = this.b;
        switch (b) {
            case 0:
                j37Var.b.i.I(((Integer) pair.first).intValue(), (z27) pair.second);
                break;
            default:
                j37Var.b.i.y(((Integer) pair.first).intValue(), (z27) pair.second);
                break;
        }
    }
}
