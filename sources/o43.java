// default package

import org.json.JSONException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class o43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s43 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ o43(s43 s43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = s43Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        s43 s43Var = this.b;
        switch (b) {
            case 0:
                d43 d43Var = s43Var.f;
                if (d43Var != null) {
                    d43Var.r(new o33(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            default:
                d43 d43Var2 = s43Var.f;
                if (d43Var2 == null) {
                    vy5.f("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                d43Var2.r((message == null || message.length() <= 0) ? new o33(new h1((byte) 4), "Unknown error") : new o33(new h1((byte) 4), message));
                return;
        }
    }
}
