// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jle implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ jle(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        kwf kwfVar = (kwf) obj;
        switch (b) {
            case 0:
                if (kwfVar != null && z && yle.vm.add(str)) {
                    xle xleVar = yle.I;
                    wle i = xleVar != null ? xleVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        yle.t1(true);
                        break;
                    }
                }
                break;
            default:
                if (kwfVar != null && z && yle.vm.add(str)) {
                    xle xleVar2 = yle.I;
                    tle tleVar = xleVar2 != null ? xleVar2.m0 : null;
                    if (tleVar != null && str.equals(tleVar.c)) {
                        yle.t1(true);
                        break;
                    }
                }
                break;
        }
    }
}
