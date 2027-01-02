// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class jqa implements xjf {
    public final /* synthetic */ bta a;
    public final /* synthetic */ uy4 b;
    public final /* synthetic */ xk c;
    public final /* synthetic */ kxc d;
    public final /* synthetic */ long e;
    public final /* synthetic */ h1d f;
    public final /* synthetic */ boolean g;

    public /* synthetic */ jqa(bta btaVar, uy4 uy4Var, xk xkVar, kxc kxcVar, long j, h1d h1dVar, boolean z) {
        this.a = btaVar;
        this.b = uy4Var;
        this.c = xkVar;
        this.d = kxcVar;
        this.e = j;
        this.f = h1dVar;
        this.g = z;
    }

    @Override // xjf
    public final void a(Object obj) {
        oqd oqdVar = (oqd) obj;
        final bta btaVar = this.a;
        btaVar.e2.setLoading(false);
        final uy4 uy4Var = this.b;
        if (uy4Var != null) {
            uy4Var.A0(false);
        }
        if (oqdVar == null) {
            return;
        }
        gsa gsaVar = new gsa(this.c, oqdVar);
        Context context = btaVar.getContext();
        ave aveVar = btaVar.K0;
        int i = btaVar.a;
        String s1 = btaVar.s1();
        final kxc kxcVar = this.d;
        final long j = this.e;
        final h1d h1dVar = this.f;
        final boolean z = this.g;
        hsa hsaVar = new hsa(context, aveVar, kxcVar, gsaVar, i, j, s1, false, new qjf() { // from class: rqa
            @Override // qjf
            public final void a(Object obj2, Object obj3) {
                gsa gsaVar2 = (gsa) obj2;
                o11 o11Var = (o11) obj3;
                o11Var.d();
                bta btaVar2 = bta.this;
                nva u = nva.u(btaVar2.a, gsaVar2.a);
                oqd oqdVar2 = gsaVar2.b;
                kxc kxcVar2 = kxcVar;
                long j2 = j;
                u.f(oqdVar2, kxcVar2, j2, h1dVar, z, new h68(btaVar2, o11Var, kxcVar2, j2, uy4Var, (byte) 1));
            }
        });
        hsaVar.p = h1dVar;
        hsaVar.q = z;
        if (ww7.g(btaVar.a, kxcVar, j)) {
            hsaVar.k = new yt0(btaVar, kxcVar, j, h1dVar, z, uy4Var, (byte) 7);
        }
        hsaVar.b();
    }
}
