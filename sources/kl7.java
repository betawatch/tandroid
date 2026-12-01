// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
