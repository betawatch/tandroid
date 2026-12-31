// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class up7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq7 b;

    public /* synthetic */ up7(rq7 rq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new zf7(rq7Var, tLObject, (byte) 24));
                break;
            default:
                if (!(tLObject instanceof g8d)) {
                    rq7Var.getClass();
                    break;
                } else {
                    rq7Var.getMessagesController().d4((g8d) tLObject, false);
                    break;
                }
        }
    }
}
