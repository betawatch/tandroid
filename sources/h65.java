// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class h65 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjf b;

    public /* synthetic */ h65(rjf rjfVar, byte b) {
        this.a = b;
        this.b = rjfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new rt2(rjfVar, tLObject, jxbVar, (byte) 1));
                break;
            case 1:
                pm.h3(new rt2(rjfVar, tLObject, jxbVar, (byte) 3));
                break;
            default:
                pm.h3(new rt2(rjfVar, tLObject, jxbVar, (byte) 2));
                break;
        }
    }
}
