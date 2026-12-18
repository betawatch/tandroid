// default package

import org.json.JSONException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t63 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ p63(t63 t63Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = t63Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        t63 t63Var = this.b;
        switch (b) {
            case 0:
                e63 e63Var = t63Var.f;
                if (e63Var != null) {
                    e63Var.b(new p53(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            default:
                e63 e63Var2 = t63Var.f;
                if (e63Var2 == null) {
                    j36.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                e63Var2.b((message == null || message.length() <= 0) ? new p53(new h1((byte) 4), "Unknown error") : new p53(new h1((byte) 4), message));
                return;
        }
    }
}
