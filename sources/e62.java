// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class e62 implements j62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ e62(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // j62
    public final String run() {
        an8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = an8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = an8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return bxb.k(sb, str, g);
    }
}
