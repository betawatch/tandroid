// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        fc8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = fc8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = fc8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return utb.k(sb, str, g);
    }
}
