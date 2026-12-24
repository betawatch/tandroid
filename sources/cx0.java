// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ hy0 d;
    public final /* synthetic */ jy0 e;

    public /* synthetic */ cx0(String[] strArr, int i, hy0 hy0Var, jy0 jy0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = hy0Var;
        this.e = jy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy0 jy0Var = this.e;
        hy0 hy0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        my0.t(i, hy0Var, jy0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    my0.t(i, hy0Var, jy0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}
