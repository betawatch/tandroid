// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class o35 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ gfc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o35(boolean[] zArr, gfc gfcVar) {
        super(3);
        this.X = zArr;
        this.Y = gfcVar;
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
