// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class od4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ od4(ud4 ud4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = ud4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        ud4 ud4Var = this.b;
        switch (b) {
            case 0:
                ud4Var.f0(document, z);
                break;
            default:
                ud4Var.c0(document, z);
                break;
        }
    }
}
