// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c42 implements h42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ c42(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // h42
    public final String run() {
        ec8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = ec8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = ec8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return ttb.k(sb, str, g);
    }
}
