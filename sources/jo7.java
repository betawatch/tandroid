// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jo7 {
    public final swe a;
    public final bxe b;
    public final axe c;
    public final j1f d;
    public final boolean e;
    public final boolean f;
    public int g;
    public dt4 h;

    public jo7(swe sweVar, bxe bxeVar, axe axeVar) {
        this.a = sweVar;
        this.b = bxeVar;
        this.c = axeVar;
        int i = sweVar.b;
        dt4 dt4Var = sweVar.g;
        this.e = i == 2;
        this.f = Objects.equals(dt4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(dt4Var.t) ? new j1f() : null;
    }
}
