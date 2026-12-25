// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class gk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ gk4(mk4 mk4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = mk4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        mk4 mk4Var = this.b;
        switch (b) {
            case 0:
                mk4Var.g0(document, z);
                break;
            default:
                mk4Var.d0(document, z);
                break;
        }
    }
}
