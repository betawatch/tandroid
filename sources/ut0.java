// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut0 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu0 b;

    public /* synthetic */ ut0(eu0 eu0Var, byte b) {
        this.a = b;
        this.b = eu0Var;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.p0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.o0((ArrayList) obj);
                break;
        }
    }
}
