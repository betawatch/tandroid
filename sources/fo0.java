// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ qic c;

    public /* synthetic */ fo0(qic qicVar, qic qicVar2, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = qicVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                pl.e3(new bw6(tL_error, this.b, this.c));
                break;
            default:
                pl.e3(new dd7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
