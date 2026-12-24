// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv0 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv0 b;

    public /* synthetic */ nv0(wv0 wv0Var, byte b) {
        this.a = b;
        this.b = wv0Var;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.x0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.w0((ArrayList) obj);
                break;
        }
    }
}
