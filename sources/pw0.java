// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pw0 extends bp3 {
    public final /* synthetic */ boolean[] M4;
    public final /* synthetic */ kx0 N4;
    public final /* synthetic */ nx0 O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw0(nx0 nx0Var, Bundle bundle, boolean[] zArr, kx0 kx0Var) {
        super(bundle);
        this.O4 = nx0Var;
        this.M4 = zArr;
        this.N4 = kx0Var;
    }

    @Override // bp3, org.telegram.ui.ActionBar.e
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
