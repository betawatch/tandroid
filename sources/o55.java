// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class o55 extends PasscodeActivity {
    public final /* synthetic */ boolean[] a0;
    public final /* synthetic */ xjf b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o55(boolean[] zArr, xjf xjfVar) {
        super(3);
        this.a0 = zArr;
        this.b0 = xjfVar;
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
