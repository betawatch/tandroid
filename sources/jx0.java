// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jx0 extends yp3 {
    public final /* synthetic */ boolean[] M4;
    public final /* synthetic */ ey0 N4;
    public final /* synthetic */ hy0 O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx0(hy0 hy0Var, Bundle bundle, boolean[] zArr, ey0 ey0Var) {
        super(bundle);
        this.O4 = hy0Var;
        this.M4 = zArr;
        this.N4 = ey0Var;
    }

    @Override // yp3, org.telegram.ui.ActionBar.e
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
