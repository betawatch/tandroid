// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g62 implements l62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ g62(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // l62
    public final String run() {
        ao8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = ao8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = ao8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return xyb.j(sb, str, g);
    }
}
