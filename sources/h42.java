// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        vf8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = vf8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = vf8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return j4c.k(sb, str, g);
    }
}
