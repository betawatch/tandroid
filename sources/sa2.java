// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za2 b;

    public /* synthetic */ sa2(za2 za2Var, byte b) {
        this.a = b;
        this.b = za2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        za2 za2Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new to1(za2Var, tL_error, tLObject, (byte) 16));
                break;
            case 1:
                ul.e3(new ua2(za2Var, (byte) 1));
                break;
            default:
                za2Var.getClass();
                ul.e3(new ua2(za2Var, (byte) 4));
                break;
        }
    }
}
