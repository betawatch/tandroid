// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p32 implements u32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ p32(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // u32
    public final String run() {
        ob8 f;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                f = ob8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                f = ob8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return nsb.l(sb, str, f);
    }
}
