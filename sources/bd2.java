// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd2 b;

    public /* synthetic */ bd2(jd2 jd2Var, byte b) {
        this.a = b;
        this.b = jd2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jd2 jd2Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new jr1(jd2Var, tL_error, tLObject, (byte) 14));
                break;
            case 1:
                cn.g3(new dd2(jd2Var, (byte) 2));
                break;
            default:
                jd2Var.getClass();
                cn.g3(new dd2(jd2Var, (byte) 3));
                break;
        }
    }
}
