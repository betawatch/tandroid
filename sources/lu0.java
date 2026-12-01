// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lu0 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw0 b;
    public final /* synthetic */ aw0 c;

    public /* synthetic */ lu0(cw0 cw0Var, aw0 aw0Var, byte b) {
        this.a = b;
        this.b = cw0Var;
        this.c = aw0Var;
    }

    @Override // shc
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
