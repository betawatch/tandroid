// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class mv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ sw0 d;
    public final /* synthetic */ uw0 e;

    public /* synthetic */ mv0(String[] strArr, int i, sw0 sw0Var, uw0 uw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = sw0Var;
        this.e = uw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uw0 uw0Var = this.e;
        sw0 sw0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        ww0.t(i, sw0Var, uw0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    ww0.t(i, sw0Var, uw0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
