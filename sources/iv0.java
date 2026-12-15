// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iv0 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;
    public final /* synthetic */ ww0 c;

    public /* synthetic */ iv0(zw0 zw0Var, ww0 ww0Var, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = ww0Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        ww0 ww0Var = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                zw0Var.u(ww0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                zw0Var.u(ww0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    zw0Var.u(ww0Var, "home_screen_failed", zw0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    zw0Var.u(ww0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
