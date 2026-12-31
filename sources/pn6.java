// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn6 b;

    public /* synthetic */ pn6(zn6 zn6Var, byte b) {
        this.a = b;
        this.b = zn6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        zn6 zn6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new mj6((Object) zn6Var, (Object) jxbVar, (byte) 12));
                break;
            default:
                pm.h3(new on6(zn6Var, jxbVar, tLObject, (byte) 1));
                break;
        }
    }
}
