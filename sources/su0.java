// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class su0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ yv0 d;
    public final /* synthetic */ aw0 e;

    public /* synthetic */ su0(String[] strArr, int i, yv0 yv0Var, aw0 aw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = yv0Var;
        this.e = aw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aw0 aw0Var = this.e;
        yv0 yv0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        cw0.t(i, yv0Var, aw0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    cw0.t(i, yv0Var, aw0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }
}
