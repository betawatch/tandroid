// default package

import org.json.JSONException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                    f43Var.a(new q33(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = u43Var.f;
                if (f43Var2 == null) {
                    qv5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                f43Var2.a((message == null || message.length() <= 0) ? new q33(new i1((byte) 4), "Unknown error") : new q33(new i1((byte) 4), message));
                return;
        }
    }
}
