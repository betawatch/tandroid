// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv0 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw0 b;
    public final /* synthetic */ qw0 c;

    public /* synthetic */ bv0(sw0 sw0Var, qw0 qw0Var, byte b) {
        this.a = b;
        this.b = sw0Var;
        this.c = qw0Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        qw0 qw0Var = this.c;
        sw0 sw0Var = this.b;
        switch (b) {
            case 0:
                sw0Var.u(qw0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                sw0Var.u(qw0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    sw0Var.u(qw0Var, "home_screen_failed", sw0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    sw0Var.u(qw0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
