// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        fc8 f;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                f = fc8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                f = fc8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return utb.k(sb, str, f);
    }
}
