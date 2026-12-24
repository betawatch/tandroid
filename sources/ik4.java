// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ik4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ik4(ok4 ok4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = ok4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        ok4 ok4Var = this.b;
        switch (b) {
            case 0:
                ok4Var.g0(document, z);
                break;
            default:
                ok4Var.d0(document, z);
                break;
        }
    }
}
