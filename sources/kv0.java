// default package

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;

    public /* synthetic */ kv0(zw0 zw0Var, byte b) {
        this.a = b;
        this.b = zw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                dw0 dw0Var = zw0Var.c;
                if (dw0Var != null) {
                    dw0Var.b();
                }
                LaunchActivity.K();
                break;
            case 1:
                if (zw0Var.T) {
                    zw0Var.T = false;
                    dw0 dw0Var2 = zw0Var.c;
                    if (dw0Var2 != null) {
                        dw0Var2.t(false);
                    }
                }
                zw0Var.a();
                zw0Var.O = false;
                zw0Var.Q = 0L;
                zw0Var.U = false;
                vw0 vw0Var = zw0Var.a;
                if (vw0Var != null) {
                    vw0Var.onResume();
                    zw0Var.a.reload();
                    break;
                }
                break;
            default:
                xw0 xw0Var = zw0Var.K0;
                bs0 bs0Var = zw0Var.l0;
                bs0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", bs0Var.c());
                    if (bs0Var.c()) {
                        jSONObject.put("access_requested", bs0Var.d);
                        if (bs0Var.d) {
                            if (bs0Var.e && bs0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                zw0Var.u(xw0Var, "location_checked", jSONObject);
                break;
        }
    }
}
