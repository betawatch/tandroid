// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        yf8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = yf8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = yf8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return n4c.k(sb, str, g);
    }
}
