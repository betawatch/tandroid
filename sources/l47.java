// default package

import android.util.Pair;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class l47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n47 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ ue6 d;
    public final /* synthetic */ rx6 e;

    public /* synthetic */ l47(n47 n47Var, Pair pair, ue6 ue6Var, rx6 rx6Var, byte b) {
        this.a = b;
        this.b = n47Var;
        this.c = pair;
        this.d = ue6Var;
        this.e = rx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rx6 rx6Var = this.e;
        ue6 ue6Var = this.d;
        Pair pair = this.c;
        n47 n47Var = this.b;
        switch (b) {
            case 0:
                n47Var.b.i.s(((Integer) pair.first).intValue(), (d47) pair.second, ue6Var, rx6Var);
                break;
            default:
                n47Var.b.i.u(((Integer) pair.first).intValue(), (d47) pair.second, ue6Var, rx6Var);
                break;
        }
    }
}
