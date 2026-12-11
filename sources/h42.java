// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        qe8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = qe8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = qe8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return gwb.k(sb, str, g);
    }
}
