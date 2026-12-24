// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b42 implements g42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ b42(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // g42
    public final String run() {
        mh8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = mh8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = mh8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return m0c.k(sb, str, g);
    }
}
