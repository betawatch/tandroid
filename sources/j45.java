// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class j45 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ ngc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j45(boolean[] zArr, ngc ngcVar) {
        super(3);
        this.X = zArr;
        this.Y = ngcVar;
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
