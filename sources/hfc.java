// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hfc extends tfc {
    public final /* synthetic */ TwoStepVerificationActivity h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hfc(TwoStepVerificationActivity twoStepVerificationActivity, int i, TL_account.Password password) {
        super(i, 4, password);
        this.h0 = twoStepVerificationActivity;
    }

    @Override // tfc
    public final void C0() {
        this.h0.J = true;
    }
}
