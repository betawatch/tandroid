// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uf5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ vf5 c;

    public uf5(vf5 vf5Var, int i, long j) {
        this.c = vf5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(lld lldVar, pld pldVar, pld pldVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(pldVar == null ? "none" : Integer.valueOf(pldVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(pldVar2 != null ? Integer.valueOf(pldVar2.b()) : "none");
        cn.g3(new g27((Object) this.c, (Object) lldVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(lld lldVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        rk4.b(sb.toString());
        try {
            cn.g3(new g27((Object) this, (Object) lldVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            cn.g3(new tf5((Object) this, (Object) lldVar, i, (byte) 0));
        }
    }
}
