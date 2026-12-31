// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lue implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ lue(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        e4g e4gVar = (e4g) obj;
        switch (b) {
            case 0:
                if (e4gVar != null && z && ave.vm.add(str)) {
                    zue zueVar = ave.I;
                    yue i = zueVar != null ? zueVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        ave.t1(true);
                        break;
                    }
                }
                break;
            default:
                if (e4gVar != null && z && ave.vm.add(str)) {
                    zue zueVar2 = ave.I;
                    vue vueVar = zueVar2 != null ? zueVar2.m0 : null;
                    if (vueVar != null && str.equals(vueVar.c)) {
                        ave.t1(true);
                        break;
                    }
                }
                break;
        }
    }
}
