// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ tc4(zc4 zc4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = zc4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        zc4 zc4Var = this.b;
        switch (b) {
            case 0:
                zc4Var.e0(document, z);
                break;
            default:
                zc4Var.b0(document, z);
                break;
        }
    }
}
