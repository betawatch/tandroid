// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class cx0 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay0 b;

    public /* synthetic */ cx0(ay0 ay0Var, byte b) {
        this.a = b;
        this.b = ay0Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                sx0 sx0Var = ay0Var.E;
                if (sx0Var != null) {
                    if (!bool.booleanValue()) {
                        sx0Var.Q = System.currentTimeMillis();
                        sx0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        sx0Var.Q = System.currentTimeMillis();
                        sx0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                ul.e3(new c40(ay0Var, (TLRPC.UserFull) obj, (byte) 20));
                break;
        }
    }
}
