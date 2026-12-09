// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iv0 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;
    public final /* synthetic */ xw0 c;

    public /* synthetic */ iv0(zw0 zw0Var, xw0 xw0Var, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = xw0Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        xw0 xw0Var = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                zw0Var.u(xw0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                zw0Var.u(xw0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    zw0Var.u(xw0Var, "home_screen_failed", zw0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    zw0Var.u(xw0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
