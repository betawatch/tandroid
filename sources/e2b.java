// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;

    public /* synthetic */ e2b(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new h1b(c3bVar, tLObject, (byte) 1));
                break;
            case 1:
                ol.d3(new h1b(c3bVar, tLObject, (byte) 2));
                break;
            case 2:
                ol.d3(new h1b(c3bVar, tLObject, (byte) 3));
                break;
            case 3:
                ol.d3(new h1b(c3bVar, tLObject, (byte) 4));
                break;
            default:
                ol.d3(new h1b(c3bVar, tLObject, (byte) 0));
                break;
        }
    }
}
