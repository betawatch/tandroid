// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class c65 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ qic Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c65(boolean[] zArr, qic qicVar) {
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
