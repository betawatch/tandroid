// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qya implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tza b;

    public /* synthetic */ qya(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.p0(tLObject);
                break;
            default:
                tzaVar.r0(tLObject);
                break;
        }
    }
}
