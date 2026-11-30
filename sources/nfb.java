// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nfb implements ye3 {
    @Override // ye3
    public final void a(fnb fnbVar, fnb fnbVar2, int i) {
        mfb mfbVar = new mfb();
        dk6 dk6Var = (dk6) fnbVar.f;
        while (dk6Var != null && dk6Var != fnbVar2) {
            dk6 dk6Var2 = (dk6) dk6Var.f;
            mfbVar.b(dk6Var);
            dk6Var = dk6Var2;
        }
        mfbVar.g();
        dk6 dk6Var3 = (dk6) fnbVar.f;
        mfbVar.f = dk6Var3;
        if (dk6Var3 != null) {
            dk6Var3.e = mfbVar;
        }
        mfbVar.e = fnbVar;
        fnbVar.f = mfbVar;
        dk6 dk6Var4 = (dk6) fnbVar.b;
        mfbVar.b = dk6Var4;
        if (((dk6) mfbVar.f) == null) {
            dk6Var4.d = mfbVar;
        }
    }

    @Override // ye3
    public final char b() {
        return '~';
    }

    @Override // ye3
    public final int c() {
        return 2;
    }

    @Override // ye3
    public final int d(xe3 xe3Var, xe3 xe3Var2) {
        return (xe3Var.g < 2 || xe3Var2.g < 2) ? 0 : 2;
    }

    @Override // ye3
    public final char e() {
        return '~';
    }
}
