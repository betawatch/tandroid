// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ed5 extends PasscodeActivity {
    public final /* synthetic */ boolean[] a0;
    public final /* synthetic */ yvc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed5(boolean[] zArr, yvc yvcVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = yvcVar;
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
