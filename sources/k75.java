// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class k75 extends PasscodeActivity {
    public final /* synthetic */ boolean[] a0;
    public final /* synthetic */ yjf b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k75(boolean[] zArr, yjf yjfVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = yjfVar;
    }

    @Override // org.telegram.ui.PasscodeActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.a0[0]) {
            return;
        }
        this.b0.a("PASSCODE_FAILED");
    }
}
