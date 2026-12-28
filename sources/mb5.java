// default package

import org.json.JSONException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ nb5 c;

    public mb5(nb5 nb5Var, int i, long j) {
        this.c = nb5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(jwf jwfVar, nwf nwfVar, nwf nwfVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(nwfVar == null ? "none" : Integer.valueOf(nwfVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(nwfVar2 != null ? Integer.valueOf(nwfVar2.b()) : "none");
        nm.h3(new qv6((Object) this.c, (Object) jwfVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(jwf jwfVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        tg4.b(sb.toString());
        try {
            nm.h3(new qv6((Object) this, (Object) jwfVar, i, (Object) twh.c(str), (byte) 26));
        } catch (JSONException unused) {
            nm.h3(new lb5((Object) this, (Object) jwfVar, i, (byte) 0));
        }
    }
}
