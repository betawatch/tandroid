// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
