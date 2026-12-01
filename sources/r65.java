// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class r65 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ s65 c;

    public r65(s65 s65Var, int i, long j) {
        this.c = s65Var;
        this.a = i;
        this.b = j;
    }

    public final void a(i4d i4dVar, m4d m4dVar, m4d m4dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(m4dVar == null ? "none" : Integer.valueOf(m4dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(m4dVar2 != null ? Integer.valueOf(m4dVar2.b()) : "none");
        gl.d3(new ls6((Object) this.c, (Object) i4dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(i4d i4dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ae4.b(sb.toString());
        try {
            gl.d3(new ls6((Object) this, (Object) i4dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            gl.d3(new mi7((Object) this, (Object) i4dVar, i, (byte) 29));
        }
    }
}
