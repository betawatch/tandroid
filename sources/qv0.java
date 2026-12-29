// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx0 b;
    public final /* synthetic */ fx0 c;

    public /* synthetic */ qv0(hx0 hx0Var, fx0 fx0Var, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = fx0Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        fx0 fx0Var = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                hx0Var.u(fx0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                hx0Var.u(fx0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    hx0Var.u(fx0Var, "home_screen_failed", hx0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    hx0Var.u(fx0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
