// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ge5 extends PasscodeActivity {
    public final /* synthetic */ boolean[] a0;
    public final /* synthetic */ qhe b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge5(boolean[] zArr, qhe qheVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = qheVar;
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
