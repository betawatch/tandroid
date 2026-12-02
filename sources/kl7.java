// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
