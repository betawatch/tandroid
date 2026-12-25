// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rw8 extends tx4 {
    public final kbc f;

    public rw8(lbc lbcVar) {
        super(lbcVar);
        this.f = new kbc();
    }

    @Override // tx4, lbc
    public final ibc f(int i, ibc ibcVar, boolean z) {
        lbc lbcVar = this.e;
        ibc f = lbcVar.f(i, ibcVar, z);
        if (!lbcVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = ibcVar.a;
        Object obj2 = ibcVar.b;
        int i2 = ibcVar.c;
        long j = ibcVar.d;
        long j2 = ibcVar.e;
        ha haVar = ha.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
