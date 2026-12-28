// default package

import org.json.JSONException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class n43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r43 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ n43(r43 r43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = r43Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        r43 r43Var = this.b;
        switch (b) {
            case 0:
                c43 c43Var = r43Var.f;
                if (c43Var != null) {
                    c43Var.r(new n33(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            default:
                c43 c43Var2 = r43Var.f;
                if (c43Var2 == null) {
                    uy5.f("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                c43Var2.r((message == null || message.length() <= 0) ? new n33(new h1((byte) 4), "Unknown error") : new n33(new h1((byte) 4), message));
                return;
        }
    }
}
