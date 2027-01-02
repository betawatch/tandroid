// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uv0 extends dk3 {
    public final /* synthetic */ boolean[] M4;
    public final /* synthetic */ qw0 N4;
    public final /* synthetic */ sw0 O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv0(sw0 sw0Var, Bundle bundle, boolean[] zArr, qw0 qw0Var) {
        super(bundle);
        this.O4 = sw0Var;
        this.M4 = zArr;
        this.N4 = qw0Var;
    }

    @Override // dk3, org.telegram.ui.ActionBar.e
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
