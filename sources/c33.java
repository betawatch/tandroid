// default package

import org.json.JSONException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g33 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ c33(g33 g33Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = g33Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        g33 g33Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = g33Var.f;
                if (s23Var != null) {
                    s23Var.a(new c23(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var2 = g33Var.f;
                if (s23Var2 == null) {
                    xt5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                s23Var2.a((message == null || message.length() <= 0) ? new c23(new i1((byte) 4), "Unknown error") : new c23(new i1((byte) 4), message));
                return;
        }
    }
}
