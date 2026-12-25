// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class bx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ gy0 d;
    public final /* synthetic */ iy0 e;

    public /* synthetic */ bx0(String[] strArr, int i, gy0 gy0Var, iy0 iy0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = gy0Var;
        this.e = iy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iy0 iy0Var = this.e;
        gy0 gy0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        ly0.t(i, gy0Var, iy0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    ly0.t(i, gy0Var, iy0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }
}
