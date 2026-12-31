// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class oza implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l0b b;

    public /* synthetic */ oza(l0b l0bVar, byte b) {
        this.a = b;
        this.b = l0bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        l0b l0bVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new qza(l0bVar, tLObject, (byte) 0));
                break;
            case 1:
                pm.h3(new qza(l0bVar, tLObject, (byte) 1));
                break;
            case 2:
                pm.h3(new qza(l0bVar, tLObject, (byte) 2));
                break;
            case 3:
                pm.h3(new qza(l0bVar, tLObject, (byte) 3));
                break;
            default:
                pm.h3(new qza(l0bVar, tLObject, (byte) 5));
                break;
        }
    }
}
