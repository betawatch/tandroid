// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mm6(vm6 vm6Var, String str, byte b) {
        this.a = b;
        this.b = vm6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        vm6 vm6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new om6(vm6Var, tL_error, str, tLObject));
                break;
            default:
                nm.h3(new om6(vm6Var, tL_error, tLObject, str));
                break;
        }
    }
}
