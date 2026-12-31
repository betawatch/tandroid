// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv0 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww0 b;
    public final /* synthetic */ uw0 c;

    public /* synthetic */ fv0(ww0 ww0Var, uw0 uw0Var, byte b) {
        this.a = b;
        this.b = ww0Var;
        this.c = uw0Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        uw0 uw0Var = this.c;
        ww0 ww0Var = this.b;
        switch (b) {
            case 0:
                ww0Var.u(uw0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                ww0Var.u(uw0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    ww0Var.u(uw0Var, "home_screen_failed", ww0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    ww0Var.u(uw0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
