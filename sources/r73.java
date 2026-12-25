// default package

import org.json.JSONException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class r73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v73 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ r73(v73 v73Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = v73Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        v73 v73Var = this.b;
        switch (b) {
            case 0:
                g73 g73Var = v73Var.f;
                if (g73Var != null) {
                    g73Var.b(new q63(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            default:
                g73 g73Var2 = v73Var.f;
                if (g73Var2 == null) {
                    n46.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                g73Var2.b((message == null || message.length() <= 0) ? new q63(new h1((byte) 4), "Unknown error") : new q63(new h1((byte) 4), message));
                return;
        }
    }
}
