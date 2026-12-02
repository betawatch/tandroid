// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
        pb8 f;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                f = pb8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                f = pb8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return psb.l(sb, str, f);
    }
}
