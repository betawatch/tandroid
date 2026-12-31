// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ge4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ge4(le4 le4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = le4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        le4 le4Var = this.b;
        switch (b) {
            case 0:
                le4Var.g0(document, z);
                break;
            default:
                le4Var.d0(document, z);
                break;
        }
    }
}
