// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class od4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ od4(ud4 ud4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = ud4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        ud4 ud4Var = this.b;
        switch (b) {
            case 0:
                ud4Var.f0(document, z);
                break;
            default:
                ud4Var.c0(document, z);
                break;
        }
    }
}
