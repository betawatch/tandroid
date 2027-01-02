// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class l45 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjf b;

    public /* synthetic */ l45(qjf qjfVar, byte b) {
        this.a = b;
        this.b = qjfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        qjf qjfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new us2(qjfVar, tLObject, bvbVar, (byte) 1));
                break;
            case 1:
                pm.h3(new us2(qjfVar, tLObject, bvbVar, (byte) 3));
                break;
            default:
                pm.h3(new us2(qjfVar, tLObject, bvbVar, (byte) 2));
                break;
        }
    }
}
