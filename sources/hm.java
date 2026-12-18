// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm implements om {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm b;

    public /* synthetic */ hm(rm rmVar, byte b) {
        this.a = b;
        this.b = rmVar;
    }

    @Override // om
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        rm rmVar = this.b;
        switch (b) {
            case 0:
                rmVar.e = document;
                rmVar.i(false);
                break;
            default:
                rmVar.e = document;
                rmVar.i(false);
                break;
        }
    }
}
