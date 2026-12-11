// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c77 extends xp {
    public final /* synthetic */ i77 c;

    public c77(i77 i77Var) {
        this.c = i77Var;
    }

    @Override // xp
    public final int i(int i) {
        i77 i77Var = this.c;
        y67 y67Var = i77Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = y67Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (y67Var.I() != null || y67Var.V != null) {
            i = i2;
        }
        b77 b77Var = i77Var.d;
        b77Var.z1();
        return b77Var.R.get(i);
    }
}
