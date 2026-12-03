// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul implements bm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em b;

    public /* synthetic */ ul(em emVar, byte b) {
        this.a = b;
        this.b = emVar;
    }

    @Override // bm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        em emVar = this.b;
        switch (b) {
            case 0:
                emVar.e = document;
                emVar.i(false);
                break;
            default:
                emVar.e = document;
                emVar.i(false);
                break;
        }
    }
}
