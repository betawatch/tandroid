// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dx0 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by0 b;

    public /* synthetic */ dx0(by0 by0Var, byte b) {
        this.a = b;
        this.b = by0Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                tx0 tx0Var = by0Var.E;
                if (tx0Var != null) {
                    if (!bool.booleanValue()) {
                        tx0Var.Q = System.currentTimeMillis();
                        tx0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        tx0Var.Q = System.currentTimeMillis();
                        tx0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                bm.g3(new d40(by0Var, (TLRPC.UserFull) obj, (byte) 21));
                break;
        }
    }
}
