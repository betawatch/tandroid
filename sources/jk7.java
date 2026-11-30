// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jk7 {
    public final n5c a;
    public final w5c b;
    public final v5c c;
    public final dac d;
    public final boolean e;
    public final boolean f;
    public int g;
    public np4 h;

    public jk7(n5c n5cVar, w5c w5cVar, v5c v5cVar) {
        this.a = n5cVar;
        this.b = w5cVar;
        this.c = v5cVar;
        int i = n5cVar.b;
        np4 np4Var = n5cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(np4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(np4Var.t) ? new dac() : null;
    }
}
