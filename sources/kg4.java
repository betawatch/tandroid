// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ kg4(pg4 pg4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = pg4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        pg4 pg4Var = this.b;
        switch (b) {
            case 0:
                pg4Var.g0(document, z);
                break;
            default:
                pg4Var.d0(document, z);
                break;
        }
    }
}
