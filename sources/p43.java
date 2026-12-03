// default package

import org.json.JSONException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class p43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t43 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ p43(t43 t43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = t43Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        t43 t43Var = this.b;
        switch (b) {
            case 0:
                e43 e43Var = t43Var.f;
                if (e43Var != null) {
                    e43Var.a(new p33(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
            default:
                e43 e43Var2 = t43Var.f;
                if (e43Var2 == null) {
                    pv5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                e43Var2.a((message == null || message.length() <= 0) ? new p33(new i1((byte) 4), "Unknown error") : new p33(new i1((byte) 4), message));
                return;
        }
    }
}
