// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ke4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ke4(qe4 qe4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                qe4Var.f0(document, z);
                break;
            default:
                qe4Var.c0(document, z);
                break;
        }
    }
}
