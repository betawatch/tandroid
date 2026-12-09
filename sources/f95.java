// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class f95 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ g95 c;

    public f95(g95 g95Var, int i, long j) {
        this.c = g95Var;
        this.a = i;
        this.b = j;
    }

    public final void a(y7d y7dVar, c8d c8dVar, c8d c8dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(c8dVar == null ? "none" : Integer.valueOf(c8dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(c8dVar2 != null ? Integer.valueOf(c8dVar2.b()) : "none");
        bm.f3(new av6((Object) this.c, (Object) y7dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(y7d y7dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        mf4.b(sb.toString());
        try {
            bm.f3(new av6((Object) this, (Object) y7dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.f3(new cl7((Object) this, (Object) y7dVar, i, (byte) 29));
        }
    }
}
