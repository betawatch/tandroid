// default package

import org.json.JSONException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class l53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p53 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ l53(p53 p53Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = p53Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = p53Var.f;
                if (a53Var != null) {
                    a53Var.M(new l43(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    dy5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var2 = p53Var.f;
                if (a53Var2 == null) {
                    dy5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                a53Var2.M((message == null || message.length() <= 0) ? new l43(new i1((byte) 4), "Unknown error") : new l43(new i1((byte) 4), message));
                return;
        }
    }
}
