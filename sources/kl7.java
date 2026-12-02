// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class kl7 {
    public final u6c a;
    public final d7c b;
    public final c7c c;
    public final lbc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public jq4 h;

    public kl7(u6c u6cVar, d7c d7cVar, c7c c7cVar) {
        this.a = u6cVar;
        this.b = d7cVar;
        this.c = c7cVar;
        int i = u6cVar.b;
        jq4 jq4Var = u6cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(jq4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(jq4Var.t) ? new lbc() : null;
    }
}
