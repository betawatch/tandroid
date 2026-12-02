// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ev0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kw0 d;
    public final /* synthetic */ mw0 e;

    public /* synthetic */ ev0(String[] strArr, int i, kw0 kw0Var, mw0 mw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = kw0Var;
        this.e = mw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mw0 mw0Var = this.e;
        kw0 kw0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        ow0.t(i, kw0Var, mw0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    ow0.t(i, kw0Var, mw0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
