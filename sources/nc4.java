// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class nc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ nc4(tc4 tc4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = tc4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        tc4 tc4Var = this.b;
        switch (b) {
            case 0:
                tc4Var.e0(document, z);
                break;
            default:
                tc4Var.b0(document, z);
                break;
        }
    }
}
