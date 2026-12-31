// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn3 b;

    public /* synthetic */ kw5(bn3 bn3Var, byte b) {
        this.a = b;
        this.b = bn3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        bn3 bn3Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new vv5(bn3Var, jxbVar, tLObject, (byte) 2));
                break;
            default:
                pm.h3(new b85(bn3Var, jxbVar, (byte) 24));
                break;
        }
    }
}
