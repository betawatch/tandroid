// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l42 implements q42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ l42(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // q42
    public final String run() {
        ze8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = ze8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = ze8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return kwb.k(sb, str, g);
    }
}
