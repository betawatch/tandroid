// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qua implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nva b;

    public /* synthetic */ qua(nva nvaVar, byte b) {
        this.a = b;
        this.b = nvaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        nva nvaVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new sua(nvaVar, tLObject, (byte) 0));
                break;
            case 1:
                pm.h3(new sua(nvaVar, tLObject, (byte) 1));
                break;
            case 2:
                pm.h3(new sua(nvaVar, tLObject, (byte) 2));
                break;
            case 3:
                pm.h3(new sua(nvaVar, tLObject, (byte) 3));
                break;
            default:
                pm.h3(new sua(nvaVar, tLObject, (byte) 5));
                break;
        }
    }
}
