// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bw0 extends bm3 {
    public final /* synthetic */ boolean[] J4;
    public final /* synthetic */ xw0 K4;
    public final /* synthetic */ zw0 L4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw0(zw0 zw0Var, Bundle bundle, boolean[] zArr, xw0 xw0Var) {
        super(bundle);
        this.L4 = zw0Var;
        this.J4 = zArr;
        this.K4 = xw0Var;
    }

    @Override // bm3, org.telegram.ui.ActionBar.e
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
