// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ ij6(jj6 jj6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = jj6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new fj6(this.b, jxbVar, this.c, this.d, tLObject));
                break;
            default:
                pm.h3(new fj6(this.b, jxbVar, tLObject, this.c, this.d));
                break;
        }
    }
}
