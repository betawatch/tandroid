// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class af4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ af4(gf4 gf4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                gf4Var.f0(document, z);
                break;
            default:
                gf4Var.c0(document, z);
                break;
        }
    }
}
