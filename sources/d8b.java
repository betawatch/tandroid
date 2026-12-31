// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d8b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ t8b c;
    public final /* synthetic */ yjf d;

    public /* synthetic */ d8b(t8b t8bVar, long j, yjf yjfVar, byte b) {
        this.a = b;
        this.c = t8bVar;
        this.b = j;
        this.d = yjfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new a69((Object) this, (Object) tLObject, this.b, this.d, (byte) 11));
                break;
            default:
                pm.h3(new a69((Object) this, (Object) tLObject, this.b, (Object) this.d, (byte) 12));
                break;
        }
    }
}
