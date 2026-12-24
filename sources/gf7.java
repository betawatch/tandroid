// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gf7 extends zq {
    public final /* synthetic */ mf7 c;

    public gf7(mf7 mf7Var) {
        this.c = mf7Var;
    }

    @Override // zq
    public final int i(int i) {
        mf7 mf7Var = this.c;
        cf7 cf7Var = mf7Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = cf7Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (cf7Var.I() != null || cf7Var.Y != null) {
            i = i2;
        }
        ff7 ff7Var = mf7Var.d;
        ff7Var.z1();
        return ff7Var.R.get(i);
    }
}
