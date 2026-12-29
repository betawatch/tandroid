// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class op7 {
    public final wze a;
    public final f0f b;
    public final e0f c;
    public final b5f d;
    public final boolean e;
    public final boolean f;
    public int g;
    public et4 h;

    public op7(wze wzeVar, f0f f0fVar, e0f e0fVar) {
        this.a = wzeVar;
        this.b = f0fVar;
        this.c = e0fVar;
        int i = wzeVar.b;
        et4 et4Var = wzeVar.g;
        this.e = i == 2;
        this.f = Objects.equals(et4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(et4Var.t) ? new b5f() : null;
    }
}
