// default package

import android.util.Pair;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class a47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b47 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ a47(b47 b47Var, Pair pair, byte b) {
        this.a = b;
        this.b = b47Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        b47 b47Var = this.b;
        switch (b) {
            case 0:
                b47Var.b.i.I(((Integer) pair.first).intValue(), (r37) pair.second);
                break;
            default:
                b47Var.b.i.y(((Integer) pair.first).intValue(), (r37) pair.second);
                break;
        }
    }
}
