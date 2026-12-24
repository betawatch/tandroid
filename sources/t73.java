// default package

import org.json.JSONException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class t73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x73 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ t73(x73 x73Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = x73Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        x73 x73Var = this.b;
        switch (b) {
            case 0:
                i73 i73Var = x73Var.f;
                if (i73Var != null) {
                    i73Var.b(new s63(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            default:
                i73 i73Var2 = x73Var.f;
                if (i73Var2 == null) {
                    q46.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                i73Var2.b((message == null || message.length() <= 0) ? new s63(new h1((byte) 4), "Unknown error") : new s63(new h1((byte) 4), message));
                return;
        }
    }
}
