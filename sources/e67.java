// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e67 extends lp {
    public final /* synthetic */ k67 c;

    public e67(k67 k67Var) {
        this.c = k67Var;
    }

    @Override // lp
    public final int i(int i) {
        k67 k67Var = this.c;
        a67 a67Var = k67Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = a67Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (a67Var.I() != null || a67Var.V != null) {
            i = i2;
        }
        d67 d67Var = k67Var.d;
        d67Var.z1();
        return d67Var.R.get(i);
    }
}
