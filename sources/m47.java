// default package

import android.util.Pair;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class m47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n47 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ m47(n47 n47Var, Pair pair, byte b) {
        this.a = b;
        this.b = n47Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        n47 n47Var = this.b;
        switch (b) {
            case 0:
                n47Var.b.i.I(((Integer) pair.first).intValue(), (d47) pair.second);
                break;
            default:
                n47Var.b.i.y(((Integer) pair.first).intValue(), (d47) pair.second);
                break;
        }
    }
}
