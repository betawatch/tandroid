// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jw0 extends zm3 {
    public final /* synthetic */ boolean[] M4;
    public final /* synthetic */ ex0 N4;
    public final /* synthetic */ hx0 O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw0(hx0 hx0Var, Bundle bundle, boolean[] zArr, ex0 ex0Var) {
        super(bundle);
        this.O4 = hx0Var;
        this.M4 = zArr;
        this.N4 = ex0Var;
    }

    @Override // zm3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        JSONObject jSONObject;
        super.onFragmentDestroy();
        boolean[] zArr = this.M4;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        try {
            jSONObject = new JSONObject();
        } catch (Exception unused) {
            jSONObject = null;
        }
        this.O4.u(this.N4, "requested_chat_failed", jSONObject);
    }
}
