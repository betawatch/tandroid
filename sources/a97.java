// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class a97 implements gm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ul.e3(new qq6(obj, (Object) document, (byte) 19));
                break;
            case 1:
                ul.e3(new v59((f69) obj, document));
                break;
            default:
                ul.e3(new yza(obj, (Object) document, (byte) 17));
                break;
        }
    }
}
