// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn0 implements dn0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ave b;

    public /* synthetic */ fn0(ave aveVar, byte b) {
        this.a = b;
        this.b = aveVar;
    }

    @Override // dn0
    public final int g(ave aveVar, boolean z) {
        byte b = this.a;
        ave aveVar2 = this.b;
        switch (b) {
            case 0:
                if (n3h.d(yhf.w0, aveVar2)) {
                    return eve.q1(a3i.e(262144) ? 0.85f : 0.76f, eve.u0(eve.De, aveVar));
                }
                return im2.p(eve.u0(eve.De, aveVar), jq7.d4);
            case 1:
                if (n3h.d(yhf.w0, aveVar2)) {
                    return eve.q1(a3i.e(262144) ? 0.85f : 0.76f, eve.u0(eve.Ne, aveVar));
                }
                return im2.p(eve.u0(z ? eve.m8 : eve.Ne, aveVar), jq7.d4);
            default:
                if (n3h.d(yhf.w0, aveVar2)) {
                    return eve.E(eve.q1(a3i.e(262144) ? 0.85f : 0.76f, eve.u0(eve.Ne, aveVar)), aveVar);
                }
                return eve.E(im2.p(eve.u0(z ? eve.m8 : eve.Ne, aveVar), jq7.d4), aveVar);
        }
    }
}
