// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ uw0 d;
    public final /* synthetic */ ww0 e;

    public /* synthetic */ pv0(String[] strArr, int i, uw0 uw0Var, ww0 ww0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = uw0Var;
        this.e = ww0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ww0 ww0Var = this.e;
        uw0 uw0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        zw0.t(i, uw0Var, ww0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    zw0.t(i, uw0Var, ww0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
        }
    }
}
