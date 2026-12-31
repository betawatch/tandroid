// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cef extends nef {
    public final /* synthetic */ TwoStepVerificationActivity k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cef(TwoStepVerificationActivity twoStepVerificationActivity, int i, led ledVar) {
        super(i, 4, ledVar);
        this.k0 = twoStepVerificationActivity;
    }

    @Override // nef
    public final void J0() {
        this.k0.M = true;
    }
}
