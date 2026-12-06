// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class dv0 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw0 b;
    public final /* synthetic */ sw0 c;

    public /* synthetic */ dv0(uw0 uw0Var, sw0 sw0Var, byte b) {
        this.a = b;
        this.b = uw0Var;
        this.c = sw0Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        sw0 sw0Var = this.c;
        uw0 uw0Var = this.b;
        switch (b) {
            case 0:
                uw0Var.u(sw0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                uw0Var.u(sw0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    uw0Var.u(sw0Var, "home_screen_failed", uw0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    uw0Var.u(sw0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
