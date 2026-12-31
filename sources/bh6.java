// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class bh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ bh6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                if (jxbVar == null) {
                    ih6Var.getMessagesController().d4((g8d) tLObject, false);
                    break;
                }
                break;
            case 1:
                if (jxbVar == null) {
                    ih6Var.getMessagesController().d4((g8d) tLObject, false);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof xkd)) {
                    ih6Var.getClass();
                    break;
                } else {
                    xkd xkdVar = (xkd) tLObject;
                    ih6Var.getMessagesController().b4(xkdVar.pts, -1, xkdVar.pts_count);
                    break;
                }
        }
    }
}
