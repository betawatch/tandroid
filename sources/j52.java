// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j52 implements o52 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ j52(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // o52
    public final String run() {
        om8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = om8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = om8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return cyb.i(sb, str, g);
    }
}
