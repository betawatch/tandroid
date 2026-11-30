// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class t55 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ u55 c;

    public t55(u55 u55Var, int i, long j) {
        this.c = u55Var;
        this.a = i;
        this.b = j;
    }

    public final void a(f3d f3dVar, j3d j3dVar, j3d j3dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(j3dVar == null ? "none" : Integer.valueOf(j3dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(j3dVar2 != null ? Integer.valueOf(j3dVar2.b()) : "none");
        hl.d3(new nr6((Object) this.c, (Object) f3dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(f3d f3dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ed4.b(sb.toString());
        try {
            hl.d3(new nr6((Object) this, (Object) f3dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            hl.d3(new lh7((Object) this, (Object) f3dVar, i, (byte) 29));
        }
    }
}
