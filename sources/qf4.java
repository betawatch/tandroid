// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qf4(wf4 wf4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = wf4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        wf4 wf4Var = this.b;
        switch (b) {
            case 0:
                wf4Var.f0(document, z);
                break;
            default:
                wf4Var.c0(document, z);
                break;
        }
    }
}
