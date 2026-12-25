// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nx0 extends eq3 {
    public final /* synthetic */ boolean[] M4;
    public final /* synthetic */ iy0 N4;
    public final /* synthetic */ ly0 O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx0(ly0 ly0Var, Bundle bundle, boolean[] zArr, iy0 iy0Var) {
        super(bundle);
        this.O4 = ly0Var;
        this.M4 = zArr;
        this.N4 = iy0Var;
    }

    @Override // eq3, org.telegram.ui.ActionBar.e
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
