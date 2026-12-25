// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class no0 implements lo0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z6c b;

    public /* synthetic */ no0(z6c z6cVar, byte b) {
        this.a = b;
        this.b = z6cVar;
    }

    @Override // lo0
    public final int n(z6c z6cVar, boolean z) {
        byte b = this.a;
        z6c z6cVar2 = this.b;
        switch (b) {
            case 0:
                if (che.d(yuc.w0, z6cVar2)) {
                    return d7c.q1(ml6.e(262144) ? 0.85f : 0.76f, d7c.u0(d7c.De, z6cVar));
                }
                return mr2.p(d7c.u0(d7c.De, z6cVar), v28.d4);
            case 1:
                if (che.d(yuc.w0, z6cVar2)) {
                    return d7c.q1(ml6.e(262144) ? 0.85f : 0.76f, d7c.u0(d7c.Ne, z6cVar));
                }
                return mr2.p(d7c.u0(z ? d7c.m8 : d7c.Ne, z6cVar), v28.d4);
            default:
                if (che.d(yuc.w0, z6cVar2)) {
                    return d7c.E(d7c.q1(ml6.e(262144) ? 0.85f : 0.76f, d7c.u0(d7c.Ne, z6cVar)), z6cVar);
                }
                return d7c.E(mr2.p(d7c.u0(z ? d7c.m8 : d7c.Ne, z6cVar), v28.d4), z6cVar);
        }
    }
}
