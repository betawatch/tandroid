// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ cl6(ll6 ll6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = ll6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ll6 ll6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        ul.e3(new j86(ll6Var, tL_error, (byte) 21));
                        break;
                    }
                } else {
                    ul.e3(new dx5(ll6Var, this.c, tLObject, (byte) 28));
                    break;
                }
                break;
            default:
                ul.e3(new oa5(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
