// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qw0 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy0 b;
    public final /* synthetic */ ey0 c;

    public /* synthetic */ qw0(hy0 hy0Var, ey0 ey0Var, byte b) {
        this.a = b;
        this.b = hy0Var;
        this.c = ey0Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        ey0 ey0Var = this.c;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                hy0Var.u(ey0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                hy0Var.u(ey0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    hy0Var.u(ey0Var, "home_screen_failed", hy0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    hy0Var.u(ey0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
