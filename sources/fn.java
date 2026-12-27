// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn implements mn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn b;

    public /* synthetic */ fn(pn pnVar, byte b) {
        this.a = b;
        this.b = pnVar;
    }

    @Override // mn
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        pn pnVar = this.b;
        switch (b) {
            case 0:
                pnVar.e = document;
                pnVar.i(false);
                break;
            default:
                pnVar.e = document;
                pnVar.i(false);
                break;
        }
    }
}
