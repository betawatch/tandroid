// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ vw0 d;
    public final /* synthetic */ xw0 e;

    public /* synthetic */ pv0(String[] strArr, int i, vw0 vw0Var, xw0 xw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = vw0Var;
        this.e = xw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xw0 xw0Var = this.e;
        vw0 vw0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        zw0.t(i, vw0Var, xw0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    zw0.t(i, vw0Var, xw0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }
}
