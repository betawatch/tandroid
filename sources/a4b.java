// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class a4b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x4b b;

    public /* synthetic */ a4b(x4b x4bVar, byte b) {
        this.a = b;
        this.b = x4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        x4b x4bVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new d3b(x4bVar, tLObject, (byte) 1));
                break;
            case 1:
                ul.e3(new d3b(x4bVar, tLObject, (byte) 2));
                break;
            case 2:
                ul.e3(new d3b(x4bVar, tLObject, (byte) 3));
                break;
            case 3:
                ul.e3(new d3b(x4bVar, tLObject, (byte) 4));
                break;
            default:
                ul.e3(new d3b(x4bVar, tLObject, (byte) 0));
                break;
        }
    }
}
