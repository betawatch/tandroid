// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ow0 d;
    public final /* synthetic */ qw0 e;

    public /* synthetic */ iv0(String[] strArr, int i, ow0 ow0Var, qw0 qw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = ow0Var;
        this.e = qw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qw0 qw0Var = this.e;
        ow0 ow0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        sw0.t(i, ow0Var, qw0Var, "phone_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    sw0.t(i, ow0Var, qw0Var, "write_access_requested", jSONObject2);
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
        }
    }
}
