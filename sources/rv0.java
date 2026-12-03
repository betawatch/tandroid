// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rv0 extends sl3 {
    public final /* synthetic */ boolean[] J4;
    public final /* synthetic */ nw0 K4;
    public final /* synthetic */ pw0 L4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv0(pw0 pw0Var, Bundle bundle, boolean[] zArr, nw0 nw0Var) {
        super(bundle);
        this.L4 = pw0Var;
        this.J4 = zArr;
        this.K4 = nw0Var;
    }

    @Override // sl3, org.telegram.ui.ActionBar.e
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
