// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ox0 extends gq3 {
    public final /* synthetic */ boolean[] M4;
    public final /* synthetic */ jy0 N4;
    public final /* synthetic */ my0 O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox0(my0 my0Var, Bundle bundle, boolean[] zArr, jy0 jy0Var) {
        super(bundle);
        this.O4 = my0Var;
        this.M4 = zArr;
        this.N4 = jy0Var;
    }

    @Override // gq3, org.telegram.ui.ActionBar.e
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
