// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pue implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ pue(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        b4g b4gVar = (b4g) obj;
        switch (b) {
            case 0:
                if (b4gVar != null && z && eve.vm.add(str)) {
                    dve dveVar = eve.I;
                    cve i = dveVar != null ? dveVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        eve.t1(true);
                        break;
                    }
                }
                break;
            default:
                if (b4gVar != null && z && eve.vm.add(str)) {
                    dve dveVar2 = eve.I;
                    zue zueVar = dveVar2 != null ? dveVar2.m0 : null;
                    if (zueVar != null && str.equals(zueVar.c)) {
                        eve.t1(true);
                        break;
                    }
                }
                break;
        }
    }
}
