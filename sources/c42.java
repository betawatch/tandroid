// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        nd8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = nd8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = nd8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return wub.l(sb, str, g);
    }
}
