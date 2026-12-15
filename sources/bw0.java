// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bw0 extends om3 {
    public final /* synthetic */ boolean[] J4;
    public final /* synthetic */ ww0 K4;
    public final /* synthetic */ zw0 L4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw0(zw0 zw0Var, Bundle bundle, boolean[] zArr, ww0 ww0Var) {
        super(bundle);
        this.L4 = zw0Var;
        this.J4 = zArr;
        this.K4 = ww0Var;
    }

    @Override // om3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        JSONObject jSONObject;
        super.onFragmentDestroy();
        boolean[] zArr = this.J4;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        try {
            jSONObject = new JSONObject();
        } catch (Exception unused) {
            jSONObject = null;
        }
        this.L4.u(this.K4, "requested_chat_failed", jSONObject);
    }
}
