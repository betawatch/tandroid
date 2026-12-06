// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class pw6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ug0 d;

    public /* synthetic */ pw6(ug0 ug0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ug0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ug0 ug0Var = this.d;
        switch (b) {
            case 0:
                ul.e3(new n71(ug0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                ul.e3(new n71(ug0Var, (Object) tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
