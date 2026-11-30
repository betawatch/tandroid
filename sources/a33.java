// default package

import org.json.JSONException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class a33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e33 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ a33(e33 e33Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = e33Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        e33 e33Var = this.b;
        switch (b) {
            case 0:
                q23 q23Var = e33Var.f;
                if (q23Var != null) {
                    q23Var.B(new b23(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            default:
                q23 q23Var2 = e33Var.f;
                if (q23Var2 == null) {
                    us5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                q23Var2.B((message == null || message.length() <= 0) ? new b23(new i1((byte) 4), "Unknown error") : new b23(new i1((byte) 4), message));
                return;
        }
    }
}
