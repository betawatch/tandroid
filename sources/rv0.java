// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class rv0 extends sl3 {
    public final /* synthetic */ boolean[] I4;
    public final /* synthetic */ nw0 J4;
    public final /* synthetic */ pw0 K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv0(pw0 pw0Var, Bundle bundle, boolean[] zArr, nw0 nw0Var) {
        super(bundle);
        this.K4 = pw0Var;
        this.I4 = zArr;
        this.J4 = nw0Var;
    }

    @Override // sl3, org.telegram.ui.ActionBar.e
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
