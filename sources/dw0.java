// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ix0 d;
    public final /* synthetic */ kx0 e;

    public /* synthetic */ dw0(String[] strArr, int i, ix0 ix0Var, kx0 kx0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = ix0Var;
        this.e = kx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kx0 kx0Var = this.e;
        ix0 ix0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        nx0.t(i, ix0Var, kx0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    nx0.t(i, ix0Var, kx0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }
}
