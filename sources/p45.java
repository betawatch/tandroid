// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class p45 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ q45 c;

    public p45(q45 q45Var, int i, long j) {
        this.c = q45Var;
        this.a = i;
        this.b = j;
    }

    public final void a(o1d o1dVar, s1d s1dVar, s1d s1dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(s1dVar == null ? "none" : Integer.valueOf(s1dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(s1dVar2 != null ? Integer.valueOf(s1dVar2.b()) : "none");
        gl.d3(new kq6((Object) this.c, (Object) o1dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(o1d o1dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        yc4.b(sb.toString());
        try {
            gl.d3(new kq6((Object) this, (Object) o1dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            gl.d3(new ig7((Object) this, (Object) o1dVar, i, (byte) 29));
        }
    }
}
