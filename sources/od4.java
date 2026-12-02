// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
