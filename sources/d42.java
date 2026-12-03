// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d42 implements i42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ d42(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // i42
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
        return zzb.k(sb, str, g);
    }
}
