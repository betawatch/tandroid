// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class q65 extends PasscodeActivity {
    public final /* synthetic */ boolean[] X;
    public final /* synthetic */ mkc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q65(boolean[] zArr, mkc mkcVar) {
        super(3);
        this.X = zArr;
        this.Y = mkcVar;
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
