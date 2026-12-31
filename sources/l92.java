// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l92 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u92 b;

    public /* synthetic */ l92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new qo1(u92Var, jxbVar, tLObject, (byte) 15));
                break;
            case 1:
                pm.h3(new n92(u92Var, (byte) 1));
                break;
            default:
                u92Var.getClass();
                pm.h3(new n92(u92Var, (byte) 3));
                break;
        }
    }
}
