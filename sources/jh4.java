// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi4 b;

    public /* synthetic */ jh4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new c24(hi4Var, tLObject, (byte) 27));
                break;
            default:
                hi4Var.getClass();
                ol.d3(new dx2(hi4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
