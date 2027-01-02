// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ti7 {
    public final h8f a;
    public final q8f b;
    public final p8f c;
    public final gdf d;
    public final boolean e;
    public final boolean f;
    public int g;
    public wo4 h;

    public ti7(h8f h8fVar, q8f q8fVar, p8f p8fVar) {
        this.a = h8fVar;
        this.b = q8fVar;
        this.c = p8fVar;
        int i = h8fVar.b;
        wo4 wo4Var = h8fVar.g;
        this.e = i == 2;
        this.f = Objects.equals(wo4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(wo4Var.t) ? new gdf() : null;
    }
}
