// default package

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                cw0 cw0Var = zw0Var.c;
                if (cw0Var != null) {
                    cw0Var.b();
                }
                LaunchActivity.K();
                break;
            case 1:
                if (zw0Var.T) {
                    zw0Var.T = false;
                    cw0 cw0Var2 = zw0Var.c;
                    if (cw0Var2 != null) {
                        cw0Var2.t(false);
                    }
                }
                zw0Var.a();
                zw0Var.O = false;
                zw0Var.Q = 0L;
                zw0Var.U = false;
                uw0 uw0Var = zw0Var.a;
                if (uw0Var != null) {
                    uw0Var.onResume();
                    zw0Var.a.reload();
                    break;
                }
                break;
            default:
                ww0 ww0Var = zw0Var.K0;
                cs0 cs0Var = zw0Var.l0;
                cs0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", cs0Var.c());
                    if (cs0Var.c()) {
                        jSONObject.put("access_requested", cs0Var.d);
                        if (cs0Var.d) {
                            if (cs0Var.e && cs0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                zw0Var.u(ww0Var, "location_checked", jSONObject);
                break;
        }
    }
}
