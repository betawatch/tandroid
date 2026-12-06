// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rm7 {
    public final h9c a;
    public final q9c b;
    public final p9c c;
    public final ydc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public or4 h;

    public rm7(h9c h9cVar, q9c q9cVar, p9c p9cVar) {
        this.a = h9cVar;
        this.b = q9cVar;
        this.c = p9cVar;
        int i = h9cVar.b;
        or4 or4Var = h9cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(or4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(or4Var.t) ? new ydc() : null;
    }
}
