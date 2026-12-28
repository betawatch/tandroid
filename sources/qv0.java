// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx0 b;
    public final /* synthetic */ ex0 c;

    public /* synthetic */ qv0(hx0 hx0Var, ex0 ex0Var, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = ex0Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        ex0 ex0Var = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                hx0Var.u(ex0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                hx0Var.u(ex0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    hx0Var.u(ex0Var, "home_screen_failed", hx0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    hx0Var.u(ex0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
