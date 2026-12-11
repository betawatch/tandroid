// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class e95 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ f95 c;

    public e95(f95 f95Var, int i, long j) {
        this.c = f95Var;
        this.a = i;
        this.b = j;
    }

    public final void a(p7d p7dVar, t7d t7dVar, t7d t7dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(t7dVar == null ? "none" : Integer.valueOf(t7dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(t7dVar2 != null ? Integer.valueOf(t7dVar2.b()) : "none");
        am.f3(new ou6((Object) this.c, (Object) p7dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(p7d p7dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        lf4.b(sb.toString());
        try {
            am.f3(new ou6((Object) this, (Object) p7dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            am.f3(new pk7((Object) this, (Object) p7dVar, i, (byte) 29));
        }
    }
}
