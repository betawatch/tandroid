// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ek6 {
    public final bk6 a;
    public final nxc b = new nxc(0.0f);
    public final nxc c = new nxc(0.0f);
    public final nxc d = new nxc(0.0f);
    public final nxc e = new nxc(0.0f);
    public final nxc f = new nxc(0.0f);
    public final nxc g = new nxc(0.0f);

    public ek6(fk6 fk6Var, bk6 bk6Var) {
        this.a = bk6Var;
    }

    public final void a(int i, boolean z) {
        nxc nxcVar = this.c;
        nxc nxcVar2 = this.b;
        if (z) {
            nxcVar2.c = i;
            nxcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            nxcVar2.d(i);
            nxcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
