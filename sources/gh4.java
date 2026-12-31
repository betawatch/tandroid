// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh4 b;

    public /* synthetic */ gh4(yh4 yh4Var, byte b) {
        this.a = b;
        this.b = yh4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        yh4 yh4Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new hh4(yh4Var, tLObject, (byte) 2));
                break;
            default:
                yh4Var.getClass();
                pm.h3(new ih4(yh4Var, jxbVar, tLObject, (byte) 0));
                break;
        }
    }
}
