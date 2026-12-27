// default package

import org.json.JSONException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class j73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n73 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ j73(n73 n73Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = n73Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        n73 n73Var = this.b;
        switch (b) {
            case 0:
                z63 z63Var = n73Var.f;
                if (z63Var != null) {
                    z63Var.v(new j63(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            default:
                z63 z63Var2 = n73Var.f;
                if (z63Var2 == null) {
                    g46.f("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                z63Var2.v((message == null || message.length() <= 0) ? new j63(new h1((byte) 4), "Unknown error") : new j63(new h1((byte) 4), message));
                return;
        }
    }
}
