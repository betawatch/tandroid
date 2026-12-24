// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ cqc c;

    public /* synthetic */ oo0(cqc cqcVar, cqc cqcVar2, byte b) {
        this.a = b;
        this.b = cqcVar;
        this.c = cqcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.g3(new lz6(tL_error, this.b, this.c));
                break;
            default:
                bm.g3(new og7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
