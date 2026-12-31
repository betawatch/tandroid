// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ qk6(yk6 yk6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = yk6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                yk6 yk6Var = this.b;
                if (tLObject == null) {
                    if (jxbVar != null && jxbVar.text != null) {
                        pm.h3(new mj6(yk6Var, jxbVar, (byte) 5));
                        break;
                    }
                } else {
                    pm.h3(new dk6(yk6Var, this.c, tLObject, (byte) 4));
                    break;
                }
                break;
            default:
                pm.h3(new tb5((Object) this.b, (Object) jxbVar, (Object) this.c, (Object) tLObject, (byte) 18));
                break;
        }
    }
}
