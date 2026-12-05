// default package

import android.util.Pair;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class k47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n47 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ rx6 d;

    public /* synthetic */ k47(n47 n47Var, Pair pair, rx6 rx6Var, byte b) {
        this.a = b;
        this.b = n47Var;
        this.c = pair;
        this.d = rx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rx6 rx6Var = this.d;
        Pair pair = this.c;
        n47 n47Var = this.b;
        switch (b) {
            case 0:
                dc3 dc3Var = n47Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                d47 d47Var = (d47) pair.second;
                d47Var.getClass();
                dc3Var.k(intValue, d47Var, rx6Var);
                break;
            default:
                n47Var.b.i.j(((Integer) pair.first).intValue(), (d47) pair.second, rx6Var);
                break;
        }
    }
}
