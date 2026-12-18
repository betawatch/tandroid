// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ yvc c;

    public /* synthetic */ gp0(yvc yvcVar, yvc yvcVar2, byte b) {
        this.a = b;
        this.b = yvcVar;
        this.c = yvcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cm.f3(new e47(tL_error, this.b, this.c));
                break;
            default:
                cm.f3(new tl7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
