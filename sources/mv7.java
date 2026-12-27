// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mv7 {
    public final r5e a;
    public final a6e b;
    public final z5e c;
    public final qae d;
    public final boolean e;
    public final boolean f;
    public int g;
    public cx4 h;

    public mv7(r5e r5eVar, a6e a6eVar, z5e z5eVar) {
        this.a = r5eVar;
        this.b = a6eVar;
        this.c = z5eVar;
        int i = r5eVar.b;
        cx4 cx4Var = r5eVar.g;
        this.e = i == 2;
        this.f = Objects.equals(cx4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(cx4Var.t) ? new qae() : null;
    }
}
