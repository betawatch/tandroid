// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ev0 extends yk3 {
    public final /* synthetic */ boolean[] I4;
    public final /* synthetic */ aw0 J4;
    public final /* synthetic */ cw0 K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev0(cw0 cw0Var, Bundle bundle, boolean[] zArr, aw0 aw0Var) {
        super(bundle);
        this.K4 = cw0Var;
        this.I4 = zArr;
        this.J4 = aw0Var;
    }

    @Override // yk3, org.telegram.ui.ActionBar.e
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
