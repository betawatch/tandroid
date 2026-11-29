// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sv0 extends bl3 {
    public final /* synthetic */ boolean[] I4;
    public final /* synthetic */ ow0 J4;
    public final /* synthetic */ qw0 K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv0(qw0 qw0Var, Bundle bundle, boolean[] zArr, ow0 ow0Var) {
        super(bundle);
        this.K4 = qw0Var;
        this.I4 = zArr;
        this.J4 = ow0Var;
    }

    @Override // bl3, org.telegram.ui.ActionBar.e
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
