// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class q85 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ cnc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q85(boolean[] zArr, cnc cncVar) {
        super(3);
        this.X = zArr;
        this.Y = cncVar;
    }

    @Override // org.telegram.ui.PasscodeActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.X[0]) {
            return;
        }
        this.Y.a("PASSCODE_FAILED");
    }
}
