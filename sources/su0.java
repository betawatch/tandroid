// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class su0 extends dk3 {
    public final /* synthetic */ boolean[] I4;
    public final /* synthetic */ pv0 J4;
    public final /* synthetic */ rv0 K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su0(rv0 rv0Var, Bundle bundle, boolean[] zArr, pv0 pv0Var) {
        super(bundle);
        this.K4 = rv0Var;
        this.I4 = zArr;
        this.J4 = pv0Var;
    }

    @Override // dk3, org.telegram.ui.ActionBar.e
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
