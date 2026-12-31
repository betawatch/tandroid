// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sfb implements jg3 {
    @Override // jg3
    public final void a(pre preVar, pre preVar2, int i) {
        rfb rfbVar = new rfb();
        an6 an6Var = (an6) preVar.f;
        while (an6Var != null && an6Var != preVar2) {
            an6 an6Var2 = (an6) an6Var.f;
            rfbVar.b(an6Var);
            an6Var = an6Var2;
        }
        rfbVar.g();
        an6 an6Var3 = (an6) preVar.f;
        rfbVar.f = an6Var3;
        if (an6Var3 != null) {
            an6Var3.e = rfbVar;
        }
        rfbVar.e = preVar;
        preVar.f = rfbVar;
        an6 an6Var4 = (an6) preVar.b;
        rfbVar.b = an6Var4;
        if (((an6) rfbVar.f) == null) {
            an6Var4.d = rfbVar;
        }
    }

    @Override // jg3
    public final char b() {
        return '~';
    }

    @Override // jg3
    public final int c() {
        return 2;
    }

    @Override // jg3
    public final int d(ig3 ig3Var, ig3 ig3Var2) {
        return (ig3Var.g < 2 || ig3Var2.g < 2) ? 0 : 2;
    }

    @Override // jg3
    public final char e() {
        return '~';
    }
}
