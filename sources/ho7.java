// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ho7 {
    public final obc a;
    public final xbc b;
    public final wbc c;
    public final ggc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public fs4 h;

    public ho7(obc obcVar, xbc xbcVar, wbc wbcVar) {
        this.a = obcVar;
        this.b = xbcVar;
        this.c = wbcVar;
        int i = obcVar.b;
        fs4 fs4Var = obcVar.g;
        this.e = i == 2;
        this.f = Objects.equals(fs4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(fs4Var.t) ? new ggc() : null;
    }
}
