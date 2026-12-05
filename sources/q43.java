// default package

import org.json.JSONException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class q43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u43 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ q43(u43 u43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = u43Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        u43 u43Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = u43Var.f;
                if (f43Var != null) {
                    f43Var.a(new p33(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = u43Var.f;
                if (f43Var2 == null) {
                    yv5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                f43Var2.a((message == null || message.length() <= 0) ? new p33(new i1((byte) 4), "Unknown error") : new p33(new i1((byte) 4), message));
                return;
        }
    }
}
