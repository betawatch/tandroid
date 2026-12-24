// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ev0 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw0 b;
    public final /* synthetic */ sw0 c;

    public /* synthetic */ ev0(vw0 vw0Var, sw0 sw0Var, byte b) {
        this.a = b;
        this.b = vw0Var;
        this.c = sw0Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        sw0 sw0Var = this.c;
        vw0 vw0Var = this.b;
        switch (b) {
            case 0:
                vw0Var.u(sw0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                vw0Var.u(sw0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    vw0Var.u(sw0Var, "home_screen_failed", vw0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    vw0Var.u(sw0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
