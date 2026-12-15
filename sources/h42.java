// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        sf8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = sf8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = sf8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return c4c.k(sb, str, g);
    }
}
