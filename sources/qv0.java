// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qv0 extends rl3 {
    public final /* synthetic */ boolean[] I4;
    public final /* synthetic */ mw0 J4;
    public final /* synthetic */ ow0 K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv0(ow0 ow0Var, Bundle bundle, boolean[] zArr, mw0 mw0Var) {
        super(bundle);
        this.K4 = ow0Var;
        this.I4 = zArr;
        this.J4 = mw0Var;
    }

    @Override // rl3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        JSONObject jSONObject;
        super.onFragmentDestroy();
        boolean[] zArr = this.I4;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        try {
            jSONObject = new JSONObject();
        } catch (Exception unused) {
            jSONObject = null;
        }
        this.K4.u(this.J4, "requested_chat_failed", jSONObject);
    }
}
