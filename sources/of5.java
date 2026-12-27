// default package

import org.json.JSONException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class of5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ pf5 c;

    public of5(pf5 pf5Var, int i, long j) {
        this.c = pf5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(k4f k4fVar, o4f o4fVar, o4f o4fVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(o4fVar == null ? "none" : Integer.valueOf(o4fVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(o4fVar2 != null ? Integer.valueOf(o4fVar2.b()) : "none");
        an.h3(new z17((Object) this.c, (Object) k4fVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(k4f k4fVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        lk4.b(sb.toString());
        try {
            an.h3(new z17((Object) this, (Object) k4fVar, i, (Object) p4h.c(str), (byte) 26));
        } catch (JSONException unused) {
            an.h3(new nf5((Object) this, (Object) k4fVar, i, (byte) 0));
        }
    }
}
