// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class av0 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw0 b;
    public final /* synthetic */ qw0 c;

    public /* synthetic */ av0(sw0 sw0Var, qw0 qw0Var, byte b) {
        this.a = b;
        this.b = sw0Var;
        this.c = qw0Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        wv0 wv0Var;
        byte b = this.a;
        qw0 qw0Var = this.c;
        sw0 sw0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                sw0Var.u(qw0Var, "emoji_status_access_requested", sw0.x(str, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str) && (wv0Var = sw0Var.c) != null) {
                    wv0Var.f();
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (sw0Var.c != null && bool.booleanValue()) {
                    sw0Var.c.g1(bool2.booleanValue());
                }
                sw0Var.o0.i(new bv0(sw0Var, qw0Var, (byte) 1));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    fq0 fq0Var = sw0Var.n0;
                    fq0Var.e = true;
                    fq0Var.i();
                }
                sw0Var.s(qw0Var);
                break;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str2 = (String) obj2;
                if (bool3.booleanValue()) {
                    sw0Var.n0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool3.booleanValue() ? "authorized" : "failed");
                    jSONObject.put("token", str2);
                    sw0Var.u(qw0Var, "biometry_auth_requested", jSONObject);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                String str3 = (String) obj;
                dsb dsbVar = (dsb) obj2;
                if (str3 != null) {
                    sw0Var.u(qw0Var, "emoji_status_failed", sw0.x(str3, "error"));
                    break;
                } else {
                    sw0Var.u(qw0Var, "emoji_status_set", null);
                    wv0 wv0Var2 = sw0Var.c;
                    if (wv0Var2 != null) {
                        wv0Var2.U(dsbVar);
                        break;
                    }
                }
                break;
        }
    }
}
