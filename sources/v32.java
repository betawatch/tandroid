// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v32 implements a42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ v32(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // a42
    public final String run() {
        o98 f;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                f = o98.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                f = o98.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return yqb.k(sb, str, f);
    }
}
