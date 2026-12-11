// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv0 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;
    public final /* synthetic */ ww0 c;

    public /* synthetic */ iv0(zw0 zw0Var, ww0 ww0Var, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = ww0Var;
    }

    @Override // xkc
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
