// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ dh6(eh6 eh6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = eh6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new ah6(this.b, bvbVar, this.c, this.d, tLObject));
                break;
            default:
                pm.h3(new ah6(this.b, bvbVar, tLObject, this.c, this.d));
                break;
        }
    }
}
