// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni1 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj1 b;

    public /* synthetic */ ni1(kj1 kj1Var, byte b) {
        this.a = b;
        this.b = kj1Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                kj1Var.f1((ki1) obj);
                break;
            case 1:
                kj1Var.l1((ujd) obj);
                break;
            default:
                m4d m4dVar = (m4d) obj;
                kj1Var.I = m4dVar;
                kj1Var.J = m4dVar;
                kj1Var.K = m4dVar;
                kj1Var.m1(false);
                kj1Var.p1(false);
                nm.i3(new oi1(kj1Var, (byte) 0), 350L);
                break;
        }
    }
}
