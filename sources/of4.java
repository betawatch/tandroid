// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class of4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ of4(uf4 uf4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = uf4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        uf4 uf4Var = this.b;
        switch (b) {
            case 0:
                uf4Var.g0(document, z);
                break;
            default:
                uf4Var.d0(document, z);
                break;
        }
    }
}
