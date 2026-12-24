// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qw0 d;
    public final /* synthetic */ sw0 e;

    public /* synthetic */ lv0(String[] strArr, int i, qw0 qw0Var, sw0 sw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = qw0Var;
        this.e = sw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sw0 sw0Var = this.e;
        qw0 qw0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        vw0.t(i, qw0Var, sw0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    vw0.t(i, qw0Var, sw0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
