// default package

import org.json.JSONException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class t43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x43 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ t43(x43 x43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = x43Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        x43 x43Var = this.b;
        switch (b) {
            case 0:
                j43 j43Var = x43Var.f;
                if (j43Var != null) {
                    j43Var.F(new u33(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            default:
                j43 j43Var2 = x43Var.f;
                if (j43Var2 == null) {
                    dw5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                j43Var2.F((message == null || message.length() <= 0) ? new u33(new i1((byte) 4), "Unknown error") : new u33(new i1((byte) 4), message));
                return;
        }
    }
}
