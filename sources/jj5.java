// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jj5 extends ke0 {
    public final /* synthetic */ nl5 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj5(nl5 nl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.b0 = nl5Var;
    }

    @Override // ke0, i99
    public final void c() {
        nl5 nl5Var = this.b0;
        k5 k5Var = nl5Var.m1;
        kj5 kj5Var = nl5Var.k1;
        long dialogId = kj5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User b2 = wp7.w1(k5Var.a).b2(Long.valueOf(dialogId));
            kj5Var.H(null, mz5.m(k5Var.a, 0, b2), mz5.m(k5Var.a, 1, b2), false);
        }
    }
}
