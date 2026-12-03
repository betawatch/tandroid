// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class u57 extends lp {
    public final /* synthetic */ a67 c;

    public u57(a67 a67Var) {
        this.c = a67Var;
    }

    @Override // lp
    public final int i(int i) {
        a67 a67Var = this.c;
        q57 q57Var = a67Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = q57Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (q57Var.I() != null || q57Var.V != null) {
            i = i2;
        }
        t57 t57Var = a67Var.d;
        t57Var.z1();
        return t57Var.R.get(i);
    }
}
