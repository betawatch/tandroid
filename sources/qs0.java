// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs0 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at0 b;

    public /* synthetic */ qs0(at0 at0Var, byte b) {
        this.a = b;
        this.b = at0Var;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.n0(false, 0L, (TLRPC.InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj2);
                break;
            default:
                this.b.m0((ArrayList) obj);
                break;
        }
    }
}
