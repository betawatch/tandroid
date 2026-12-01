// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kl7 {
    public final s6c a;
    public final b7c b;
    public final a7c c;
    public final ibc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public kq4 h;

    public kl7(s6c s6cVar, b7c b7cVar, a7c a7cVar) {
        this.a = s6cVar;
        this.b = b7cVar;
        this.c = a7cVar;
        int i = s6cVar.b;
        kq4 kq4Var = s6cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(kq4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(kq4Var.t) ? new ibc() : null;
    }
}
