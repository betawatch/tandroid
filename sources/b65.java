// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class b65 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ qic Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b65(boolean[] zArr, qic qicVar) {
        super(3);
        this.X = zArr;
        this.Y = qicVar;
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
