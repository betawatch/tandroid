// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
