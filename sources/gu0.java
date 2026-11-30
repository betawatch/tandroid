// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ nv0 d;
    public final /* synthetic */ pv0 e;

    public /* synthetic */ gu0(String[] strArr, int i, nv0 nv0Var, pv0 pv0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = nv0Var;
        this.e = pv0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pv0 pv0Var = this.e;
        nv0 nv0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        rv0.t(i, nv0Var, pv0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    rv0.t(i, nv0Var, pv0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
        }
    }
}
