// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjf b;
    public final /* synthetic */ xjf c;

    public /* synthetic */ uo0(xjf xjfVar, xjf xjfVar2, byte b) {
        this.a = b;
        this.b = xjfVar;
        this.c = xjfVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new ar6(bvbVar, this.b, this.c));
                break;
            default:
                pm.h3(new v97(bvbVar, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
