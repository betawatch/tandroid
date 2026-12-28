// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class da5 extends PasscodeActivity {
    public final /* synthetic */ boolean[] a0;
    public final /* synthetic */ d8f b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da5(boolean[] zArr, d8f d8fVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = d8fVar;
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
