// default package

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class am7 {
    public final n7c a;
    public final w7c b;
    public final v7c c;
    public final ecc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public er4 h;

    public am7(n7c n7cVar, w7c w7cVar, v7c v7cVar) {
        this.a = n7cVar;
        this.b = w7cVar;
        this.c = v7cVar;
        int i = n7cVar.b;
        er4 er4Var = n7cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(er4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(er4Var.t) ? new ecc() : null;
    }
}
