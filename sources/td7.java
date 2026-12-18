// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class td7 extends zp {
    public final /* synthetic */ zd7 c;

    public td7(zd7 zd7Var) {
        this.c = zd7Var;
    }

    @Override // zp
    public final int i(int i) {
        zd7 zd7Var = this.c;
        pd7 pd7Var = zd7Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = pd7Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (pd7Var.I() != null || pd7Var.Y != null) {
            i = i2;
        }
        sd7 sd7Var = zd7Var.d;
        sd7Var.z1();
        return sd7Var.R.get(i);
    }
}
