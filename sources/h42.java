// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class h42 implements m42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ h42(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // m42
    public final String run() {
        ud8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = ud8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = ud8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return pvb.k(sb, str, g);
    }
}
