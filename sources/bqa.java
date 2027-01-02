// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bqa implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bta b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bqa(bta btaVar, long j, long j2, xjf xjfVar, long j3) {
        this.b = btaVar;
        this.c = j;
        this.d = j2;
        this.f = xjfVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                bta btaVar = this.b;
                btaVar.getClass();
                pm.h3(new uqa(btaVar, (bf) obj, tLObject, this.c, this.d, this.e, bvbVar));
                break;
            default:
                pm.h3(new uqa(this.b, tLObject, this.c, this.d, (xjf) obj, bvbVar, this.e));
                break;
        }
    }

    public /* synthetic */ bqa(bta btaVar, bf bfVar, long j, long j2, long j3) {
        this.b = btaVar;
        this.f = bfVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
