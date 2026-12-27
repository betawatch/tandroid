// default package

import org.json.JSONException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class k73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o73 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ k73(o73 o73Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = o73Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        o73 o73Var = this.b;
        switch (b) {
            case 0:
                a73 a73Var = o73Var.f;
                if (a73Var != null) {
                    a73Var.v(new k63(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            default:
                a73 a73Var2 = o73Var.f;
                if (a73Var2 == null) {
                    i46.f("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                a73Var2.v((message == null || message.length() <= 0) ? new k63(new h1((byte) 4), "Unknown error") : new k63(new h1((byte) 4), message));
                return;
        }
    }
}
