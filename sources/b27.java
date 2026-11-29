// default package

import android.util.Pair;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class b27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c27 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ b27(c27 c27Var, Pair pair, byte b) {
        this.a = b;
        this.b = c27Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        c27 c27Var = this.b;
        switch (b) {
            case 0:
                c27Var.b.i.I(((Integer) pair.first).intValue(), (s17) pair.second);
                break;
            default:
                c27Var.b.i.y(((Integer) pair.first).intValue(), (s17) pair.second);
                break;
        }
    }
}
