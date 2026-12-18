// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ej4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ej4(kj4 kj4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = kj4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                kj4Var.f0(document, z);
                break;
            default:
                kj4Var.c0(document, z);
                break;
        }
    }
}
