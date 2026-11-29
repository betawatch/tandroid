// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm implements tm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm b;

    public /* synthetic */ mm(wm wmVar, byte b) {
        this.a = b;
        this.b = wmVar;
    }

    @Override // tm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        wm wmVar = this.b;
        switch (b) {
            case 0:
                wmVar.e = document;
                wmVar.i(false);
                break;
            default:
                wmVar.e = document;
                wmVar.i(false);
                break;
        }
    }
}
