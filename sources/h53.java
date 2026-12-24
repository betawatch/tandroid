// default package

import org.json.JSONException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class h53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l53 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ h53(l53 l53Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = l53Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                w43 w43Var = l53Var.f;
                if (w43Var != null) {
                    w43Var.b(new h43(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            default:
                w43 w43Var2 = l53Var.f;
                if (w43Var2 == null) {
                    ry5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                w43Var2.b((message == null || message.length() <= 0) ? new h43(new i1((byte) 4), "Unknown error") : new h43(new i1((byte) 4), message));
                return;
        }
    }
}
