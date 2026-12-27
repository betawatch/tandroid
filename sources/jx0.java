// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jx0 extends zp3 {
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

    @Override // zp3, org.telegram.ui.ActionBar.e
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
