// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jw0 extends an3 {
    public final /* synthetic */ boolean[] M4;
    public final /* synthetic */ fx0 N4;
    public final /* synthetic */ hx0 O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw0(hx0 hx0Var, Bundle bundle, boolean[] zArr, fx0 fx0Var) {
        super(bundle);
        this.O4 = hx0Var;
        this.M4 = zArr;
        this.N4 = fx0Var;
    }

    @Override // an3, org.telegram.ui.ActionBar.e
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
