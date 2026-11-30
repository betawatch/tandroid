// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hj7 {
    public final g4c a;
    public final p4c b;
    public final o4c c;
    public final w8c d;
    public final boolean e;
    public final boolean f;
    public int g;
    public ip4 h;

    public hj7(g4c g4cVar, p4c p4cVar, o4c o4cVar) {
        this.a = g4cVar;
        this.b = p4cVar;
        this.c = o4cVar;
        int i = g4cVar.b;
        ip4 ip4Var = g4cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(ip4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(ip4Var.t) ? new w8c() : null;
    }
}
