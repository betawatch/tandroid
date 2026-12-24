// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class l57 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ li0 d;

    public /* synthetic */ l57(li0 li0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = li0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        li0 li0Var = this.d;
        switch (b) {
            case 0:
                cn.g3(new m91((x57) li0Var, tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                cn.g3(new m91((pq7) li0Var, tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
