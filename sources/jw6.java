// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class jw6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ pg0 d;

    public /* synthetic */ jw6(pg0 pg0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = pg0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pg0 pg0Var = this.d;
        switch (b) {
            case 0:
                pl.e3(new i71(pg0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                pl.e3(new i71(pg0Var, (Object) tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
