// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class l55 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ m55 c;

    public l55(m55 m55Var, int i, long j) {
        this.c = m55Var;
        this.a = i;
        this.b = j;
    }

    public final void a(y1d y1dVar, c2d c2dVar, c2d c2dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(c2dVar == null ? "none" : Integer.valueOf(c2dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(c2dVar2 != null ? Integer.valueOf(c2dVar2.b()) : "none");
        hm.c3(new er6((Object) this.c, (Object) y1dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(y1d y1dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        fd4.b(sb.toString());
        try {
            hm.c3(new er6((Object) this, (Object) y1dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            hm.c3(new eh7((Object) this, (Object) y1dVar, i, (byte) 29));
        }
    }
}
