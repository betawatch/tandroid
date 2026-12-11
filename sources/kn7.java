// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kn7 {
    public final v9c a;
    public final eac b;
    public final dac c;
    public final nec d;
    public final boolean e;
    public final boolean f;
    public int g;
    public sr4 h;

    public kn7(v9c v9cVar, eac eacVar, dac dacVar) {
        this.a = v9cVar;
        this.b = eacVar;
        this.c = dacVar;
        int i = v9cVar.b;
        sr4 sr4Var = v9cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(sr4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(sr4Var.t) ? new nec() : null;
    }
}
