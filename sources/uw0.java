// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class uw0 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0 b;
    public final /* synthetic */ iy0 c;

    public /* synthetic */ uw0(ly0 ly0Var, iy0 iy0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
        this.c = iy0Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        iy0 iy0Var = this.c;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                ly0Var.u(iy0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                ly0Var.u(iy0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    ly0Var.u(iy0Var, "home_screen_failed", ly0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    ly0Var.u(iy0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
