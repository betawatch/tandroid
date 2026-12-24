// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class pp7 {
    public final oec a;
    public final xec b;
    public final wec c;
    public final gjc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public is4 h;

    public pp7(oec oecVar, xec xecVar, wec wecVar) {
        this.a = oecVar;
        this.b = xecVar;
        this.c = wecVar;
        int i = oecVar.b;
        is4 is4Var = oecVar.g;
        this.e = i == 2;
        this.f = Objects.equals(is4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(is4Var.t) ? new gjc() : null;
    }
}
