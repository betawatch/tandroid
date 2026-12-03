// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
