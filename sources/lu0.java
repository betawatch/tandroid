// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lu0 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw0 b;
    public final /* synthetic */ aw0 c;

    public /* synthetic */ lu0(cw0 cw0Var, aw0 aw0Var, byte b) {
        this.a = b;
        this.b = cw0Var;
        this.c = aw0Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        aw0 aw0Var = this.c;
        cw0 cw0Var = this.b;
        switch (b) {
            case 0:
                cw0Var.u(aw0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                cw0Var.u(aw0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    cw0Var.u(aw0Var, "home_screen_failed", cw0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    cw0Var.u(aw0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
