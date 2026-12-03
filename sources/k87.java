// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k87 implements bm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pl.e3(new nr6(obj, (Object) document, (byte) 17));
                break;
            case 1:
                pl.e3(new c49((m49) obj, document));
                break;
            default:
                pl.e3(new p2b(obj, (Object) document, (byte) 6));
                break;
        }
    }
}
