// default package

import android.util.Pair;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class c47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d47 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ c47(d47 d47Var, Pair pair, byte b) {
        this.a = b;
        this.b = d47Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                d47Var.b.i.I(((Integer) pair.first).intValue(), (t37) pair.second);
                break;
            default:
                d47Var.b.i.y(((Integer) pair.first).intValue(), (t37) pair.second);
                break;
        }
    }
}
