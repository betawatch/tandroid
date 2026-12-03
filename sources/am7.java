// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class am7 {
    public final n7c a;
    public final w7c b;
    public final v7c c;
    public final ecc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public dr4 h;

    public am7(n7c n7cVar, w7c w7cVar, v7c v7cVar) {
        this.a = n7cVar;
        this.b = w7cVar;
        this.c = v7cVar;
        int i = n7cVar.b;
        dr4 dr4Var = n7cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(dr4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(dr4Var.t) ? new ecc() : null;
    }
}
