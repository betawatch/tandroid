// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ ar1(yx1 yx1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.presentFragment(yx1.na(user.id));
                break;
            default:
                yx1Var.Ja(user);
                break;
        }
    }
}
