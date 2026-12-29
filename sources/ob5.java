// default package

import org.json.JSONException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ob5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ pb5 c;

    public ob5(pb5 pb5Var, int i, long j) {
        this.c = pb5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(e0g e0gVar, i0g i0gVar, i0g i0gVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(i0gVar == null ? "none" : Integer.valueOf(i0gVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(i0gVar2 != null ? Integer.valueOf(i0gVar2.b()) : "none");
        nm.h3(new ww6((Object) this.c, (Object) e0gVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(e0g e0gVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ug4.b(sb.toString());
        try {
            nm.h3(new ww6((Object) this, (Object) e0gVar, i, (Object) j0i.c(str), (byte) 26));
        } catch (JSONException unused) {
            nm.h3(new nb5((Object) this, (Object) e0gVar, i, (byte) 0));
        }
    }
}
