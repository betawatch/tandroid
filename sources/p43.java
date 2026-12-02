// default package

import org.json.JSONException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
