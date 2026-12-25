// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cv7 {
    public final dlc a;
    public final mlc b;
    public final llc c;
    public final dqc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public gx4 h;

    public cv7(dlc dlcVar, mlc mlcVar, llc llcVar) {
        this.a = dlcVar;
        this.b = mlcVar;
        this.c = llcVar;
        int i = dlcVar.b;
        gx4 gx4Var = dlcVar.g;
        this.e = i == 2;
        this.f = Objects.equals(gx4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(gx4Var.t) ? new dqc() : null;
    }
}
